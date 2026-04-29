package com.example.bt_26_04_2026.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "redirect:/todos";
    }

    @GetMapping("/welcome")
    public String showForm() {
        return "welcome";
    }

    @PostMapping("/welcome")
    public String saveName(@RequestParam String name, HttpSession session) {
        if (name == null || name.trim().isEmpty()) {
            return "welcome";
        }
        session.setAttribute("ownerName", name);
        return "redirect:/todos";
    }
}
