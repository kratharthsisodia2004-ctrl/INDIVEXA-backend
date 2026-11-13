
package com.kratharth.indivexa.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class LoginRateLimitInterceptor implements HandlerInterceptor {

    private static final int MAX_ATTEMPTS = 5;
    private static final long WINDOW_MS = 60_000L;

    private final ConcurrentHashMap<String, AttemptWindow> attempts =
            new ConcurrentHashMap<>();

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler) throws IOException {

        long now = System.currentTimeMillis();
        String ip = request.getRemoteAddr();



        AttemptWindow window = attempts.computeIfAbsent(
                ip, key -> new AttemptWindow(now)
        );

        synchronized (window) {
            if (now - window.windowStart >= WINDOW_MS) {
                window.windowStart = now;
                window.count = 0;
            }

            if (window.count >= MAX_ATTEMPTS) {
               response.setStatus(429);
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().write(
                    "{\"message\":\"Too many login attempts. Please wait one minute.\"}"
                );
                return false;
            }

            window.count++;
            return true;
        }
    }

    private static class AttemptWindow {
        private long windowStart;
        private int count;

        private AttemptWindow(long start) {
            this.windowStart = start;
            this.count = 0;
        }
    }
}
