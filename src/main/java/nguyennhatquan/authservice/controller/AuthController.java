package nguyennhatquan.authservice.controller;

import lombok.RequiredArgsConstructor;
import nguyennhatquan.authservice.entity.User;
import nguyennhatquan.authservice.service.AuthService;
import nguyennhatquan.authservice.dto.AuthResponse;
import nguyennhatquan.authservice.dto.UserDto;
import nguyennhatquan.authservice.util.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody User user) {
        User registeredUser = authService.register(user);
        AuthResponse response = AuthResponse.builder()
                .status("success")
                .user(UserDto.fromUser(registeredUser))
                .message("User registered successfully")
                .build();
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody Map<String, String> req) {
        String token = authService.login(req.get("username"), req.get("password"));
        User user = authService.getUserByUsername(req.get("username"));
        AuthResponse response = AuthResponse.builder()
                .status("success")
                .accessToken(token)
                .user(UserDto.fromUser(user))
                .message("Login successful")
                .build();
        return ResponseEntity.ok(response);
    }

    @PostMapping("/logout")
    public ResponseEntity<AuthResponse> logout(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        String username = jwtUtil.extractUsername(token);
        User user = authService.getUserByUsername(username);

        AuthResponse response = AuthResponse.builder()
                .status("success")
                .accessToken(null)
                .user(UserDto.fromUser(user))
                .message("Logged out successfully")
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/me")
    public ResponseEntity<AuthResponse> getCurrentUser(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        String username = jwtUtil.extractUsername(token);
        User user = authService.getUserByUsername(username);

        AuthResponse response = AuthResponse.builder()
                .status("success")
                .user(UserDto.fromUser(user))
                .message("User information retrieved successfully")
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/users")
    public List<User> getUsers() {
        return authService.getAll();
    }
}
