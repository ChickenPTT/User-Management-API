package com.userAPI.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    // ✅ Thêm mapping cho root path
    @GetMapping("/")
    public String index() {
        return "forward:/index.html";
    }

    // ✅ Giữ mapping /home nếu cần
    @GetMapping("/home")
    public String home() {
        return "forward:/index.html";
    }

    // ✅ Thêm mapping cho các route khác để SPA hoạt động
    @GetMapping("/dashboard")
    public String dashboard() {
        return "forward:/index.html";
    }


    @GetMapping("/reports")
    public String reports() {
        return "forward:/index.html";
    }

    @GetMapping("/settings")
    public String settings() {
        return "forward:/index.html";
    }
}