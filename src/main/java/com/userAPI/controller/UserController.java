package com.userAPI.controller;

import com.userAPI.model.User;
import com.userAPI.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/add_user")
    @ResponseBody
    public ResponseEntity<?> createUser(@RequestBody User user) {
        User createdUser = userService.createUser(user);
        return ResponseEntity.ok(createdUser);
    }

    @GetMapping("/api")
    @ResponseBody
    public List<User> getUsersApi() {
        return userService.getAllUsers();
    }

    // @GetMapping
    // public String getUsersPage(Model model) {
    // List<User> users = userService.getAllUsers();
    // model.addAttribute("users", users); // Tương tự request.setAttribute()
    // return "admin/news/list";
    // }

    // Hiển thị form login riêng
    @GetMapping("/login")
    public String loginPage() {
        return "login"; // src/main/resources/templates/login.html
    }

    // Hiển thị trang register
    @GetMapping("/register")
    public String registerPage() {
        return "register"; // src/main/resources/templates/register.html
    }
}