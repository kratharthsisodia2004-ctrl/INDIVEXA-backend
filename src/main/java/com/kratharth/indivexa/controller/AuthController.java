    package com.kratharth.indivexa.controller;

    import com.kratharth.indivexa.entity.User;
    import com.kratharth.indivexa.model.LoginRequest;
    import com.kratharth.indivexa.model.UserResponse;
    import com.kratharth.indivexa.repository.UserRepository;
    import com.kratharth.indivexa.service.JwtService;
    import org.springframework.security.crypto.password.PasswordEncoder;
    import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
    @RestController
    @RequestMapping("/auth")
    public class AuthController {

        private final UserRepository userRepository;
        private final PasswordEncoder passwordEncoder;
        private final JwtService jwtService;

        public AuthController(
                UserRepository userRepository,
                PasswordEncoder passwordEncoder,
                JwtService jwtService) {

            this.userRepository = userRepository;
            this.passwordEncoder = passwordEncoder;
            this.jwtService = jwtService;
        }

        @PostMapping("/login")
        public String login(@RequestBody LoginRequest request) {

            User user = userRepository.findByEmail(request.getEmail())
                   .orElseThrow(() ->
    new ResponseStatusException(
        HttpStatus.UNAUTHORIZED,
        "Invalid email or password"
    ));

            if (!passwordEncoder.matches(
                    request.getPassword(),
                    user.getPassword())) {

                throw new ResponseStatusException(
    HttpStatus.UNAUTHORIZED,
    "Invalid email or password"
);
            }

            return jwtService.generateToken(
                    user.getId(),
                    user.getEmail()
            );
        }
    }