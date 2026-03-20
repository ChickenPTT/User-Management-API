package com.userAPI.controller;

import com.userAPI.model.User;
import com.userAPI.service.UserService;
import jakarta.persistence.Id;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;



@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody com.userAPI.model.RegisterRequest request) {
          try{
              User user = new User();
              user.setUsername(request.getUsername());
              user.setPassword(request.getPassword());
              User registeredUser = userService.register(user);

              Map<String, Object> response = new HashMap<>();
              response.put("message", "User registered successfully");
              response.put("username", registeredUser.getUsername());

              return ResponseEntity.ok(response);


          }catch (Exception e){
              Map<String, String> error = new HashMap<>();
              error.put("error", e.getMessage());
              return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
          }

    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody com.userAPI.model.LoginRequest request) {
        try {
            System.out.println("Login attempt - Username: " + request.getUsername());

            User user = userService.login(request.getUsername(), request.getPassword());

            if (user != null) {
                Map<String, Object> response = new HashMap<>();
                response.put("success", true);           // ✅ Thêm success flag
                response.put("message", "Login success");
                response.put("username", user.getUsername());
                response.put("role", user.getRole());     // ✅ Thêm role nếu có
                response.put("userId", user.getId());     // ✅ Thêm userId

                return ResponseEntity.ok(response);
            } else {
                Map<String, Object> error = new HashMap<>();
                error.put("success", false);
                error.put("error", "Invalid username or password");
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
            }
        } catch (Exception e) {
            e.printStackTrace();
            Map<String, Object> error = new HashMap<>();
            error.put("success", false);
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }
    }
}