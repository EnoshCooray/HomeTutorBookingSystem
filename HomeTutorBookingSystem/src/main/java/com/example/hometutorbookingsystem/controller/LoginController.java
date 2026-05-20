package com.example.hometutorbookingsystem.controller;

import com.example.hometutorbookingsystem.model.User;
import com.example.hometutorbookingsystem.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @Autowired
    private UserService userService;

    @GetMapping("/register")
    public String showRegisterPage() {
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@RequestParam String id,
                               @RequestParam String name,
                               @RequestParam String phone,
                               @RequestParam String password) {
        User user = new User(id, name, phone, password);
        userService.registerUser(user);
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String loginUser(@RequestParam String id,
                            @RequestParam String password,
                            HttpSession session,
                            Model model) {
        if (userService.authenticateUser(id, password)) {
            session.setAttribute("loggedInUserId", id);
            // Store role in session too
            User user = userService.getUserById(id);
            session.setAttribute("loggedInUserRole", user != null ? user.getRole() : "USER");
            return "redirect:/";
        } else {
            model.addAttribute("error", "Invalid ID or Password");
            return "login";
        }
    }

    @GetMapping("/logout")
    public String logoutUser(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
