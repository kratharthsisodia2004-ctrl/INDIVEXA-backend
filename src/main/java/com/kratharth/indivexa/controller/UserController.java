
package com.kratharth.indivexa.controller;
import jakarta.validation.Valid;
import com.kratharth.indivexa.entity.User;
import com.kratharth.indivexa.model.RegisterRequest;
import com.kratharth.indivexa.model.UserResponse;
import com.kratharth.indivexa.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.http.ResponseEntity;
import java.util.HashMap;
import java.util.Map;
@RestController
@RequestMapping("/users")
public class UserController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserController(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

   
@PostMapping
public UserResponse createUser(@Valid @RequestBody RegisterRequest request) {

    if (userRepository.existsByEmail(request.getEmail())) {
        throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Email already registered");
    }

    if (userRepository.existsByUsername(request.getUsername())) {
        throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Username already taken");
    }

    User user = new User();
    user.setUsername(request.getUsername());
    user.setEmail(request.getEmail());
    user.setPassword(passwordEncoder.encode(request.getPassword()));

    User savedUser = userRepository.save(user);

    return new UserResponse(
            savedUser.getId(),
            savedUser.getUsername(),
            savedUser.getRating()
    );
}

@ExceptionHandler(MethodArgumentNotValidException.class)
public ResponseEntity<Map<String, String>> handleValidationErrors(
        MethodArgumentNotValidException ex) {

    Map<String, String> errors = new HashMap<>();

    ex.getBindingResult().getFieldErrors().forEach(error ->
            errors.put(error.getField(), error.getDefaultMessage())
    );

    return ResponseEntity.badRequest().body(errors);
}

    @GetMapping
    public void getAllUsers() {
        throw new ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "Access to the user list is disabled"
        );
    }
}
