package com.B8.Inventory.Management.System.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {

    @GetMapping("/login")
    public String loginPage() {
        return "login"; // loads login.html
    }

    @GetMapping("/dashboard")
    public String dashboardPage() {
        return "dashboard"; // loads dashboard.html
    }
}

