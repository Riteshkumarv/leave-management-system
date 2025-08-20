package com.Employee_Leave_Management_System.controller;

import com.Employee_Leave_Management_System.dto.requestDto.UserRequestDTO;
import com.Employee_Leave_Management_System.entity.Role;
import com.Employee_Leave_Management_System.entity.User;
import com.Employee_Leave_Management_System.mapper.UserMapper;
import com.Employee_Leave_Management_System.repository.RoleRepository;
import com.Employee_Leave_Management_System.repository.UserRepository;
import com.Employee_Leave_Management_System.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    UserMapper userMapper;

    /**
     * Register API
     */
    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(@RequestBody UserRequestDTO userRequestDTO) {

        Role role = roleRepository.findById(userRequestDTO.getRoleId())
                .orElseThrow(() -> new RuntimeException("Role not found"));

        // Check if email already exists
        if (userRepository.findByUsername(userRequestDTO.getUsername()) != null) {
            throw new RuntimeException("this username is already registered");
        }

        User user = userMapper.toEntity(userRequestDTO , role);

        // Save to DB
        userRepository.save(user);

        // Generate JWT token
        String token = jwtUtil.generateToken(user.getUsername());

        return ResponseEntity.status(HttpStatus.CREATED).body(buildResponse(token, "User registered successfully"));
    }


    @PostMapping("/refresh")
    public ResponseEntity<?> refreshToken(@RequestBody Map<String, String> body) {
        String refreshToken = body.get("refreshToken");

        // 1. Validate refresh token
        if (refreshToken == null || !jwtUtil.validateToken(refreshToken)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Invalid or expired refresh token"));
        }

        // 2. Extract email from refresh token
        String name = jwtUtil.extractUsernameFromRefresh(refreshToken);

        // 3. Fetch user
        User existingUser = userRepository.findByUsername(name);

        // 4. Generate new access token
        String newAccessToken = jwtUtil.generateToken(existingUser.getUsername());

        // 5. Return response
        return ResponseEntity.ok(Map.of(
                "accessToken", newAccessToken,
                "message", "New access token generated successfully"
        ));
    }



    /**
     * Login API
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> userDto) {
        // 1. Find user by email
        User existingUser = userRepository.findByUsername(userDto.get("username"));

        // 2. Validate password
        if (!passwordEncoder.matches(userDto.get("password"), existingUser.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        // 3. Generate tokens
        String accessToken = jwtUtil.generateToken(existingUser.getUsername());
        String refreshToken = jwtUtil.generateRefreshToken(existingUser.getUsername());

        // 4. Return response
        return ResponseEntity.ok(Map.of(
                "accessToken", accessToken,
                "refreshToken", refreshToken,
                "message", "Login successful"
        ));
    }




    @GetMapping("/whoami")
    public Map<String, String> whoami(@RequestHeader("Authorization") String token) {
        String jwt = token.substring(7);
        String username = jwtUtil.extractUsername(jwt);
        return Map.of("username", username);
    }

    private Map<String, String> buildResponse(String token, String message) {
        Map<String, String> response = new HashMap<>();
        response.put("message", message);
        response.put("token", token);
        return response;
    }
}
