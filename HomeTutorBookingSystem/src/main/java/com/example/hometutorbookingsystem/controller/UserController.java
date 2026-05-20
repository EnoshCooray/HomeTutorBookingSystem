package com.example.hometutorbookingsystem.controller;

import com.example.hometutorbookingsystem.model.User;
import com.example.hometutorbookingsystem.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    // Helper
    private boolean isAdmin(HttpSession session) {
        return "ADMIN".equals(session.getAttribute("loggedInUserRole"));
    }

    // ─── My Profile (any logged-in user) ─────────────────────────
    @GetMapping("/profile")
    public String showProfile(HttpSession session, Model model) {
        String id = (String) session.getAttribute("loggedInUserId");
        User user = userService.getUserById(id);
        model.addAttribute("user", user);
        return "profile";
    }

    @PostMapping("/update-profile")
    public String updateProfile(@RequestParam String id,
                                @RequestParam String name,
                                @RequestParam String phone,
                                @RequestParam String password,
                                HttpSession session) {
        User existing = userService.getUserById(id);
        String role = (existing != null && existing.getRole() != null) ? existing.getRole() : "USER";

        User user = new User(id, name, phone, password);
        user.setRole(role);
        userService.updateUser(user);
        return "redirect:/profile?success=true";
    }

    // ─── Admin: View all users ────────────────────────────────────
    @GetMapping("/view-users")
    public String viewUsers(HttpSession session, Model model) {
        if (!isAdmin(session)) {
            return "redirect:/profile";
        }
        String loggedInId = (String) session.getAttribute("loggedInUserId");
        model.addAttribute("users", userService.getAllUsers());
        model.addAttribute("loggedInUserId", loggedInId);
        return "view-users";
    }

    // ─── Admin: Edit any user ─────────────────────────────────────
    @GetMapping("/edit-user/{id}")
    public String showEditUserPage(@PathVariable String id, HttpSession session, Model model) {
        if (!isAdmin(session)) return "redirect:/profile";
        User user = userService.getUserById(id);
        if (user == null) return "redirect:/view-users";
        model.addAttribute("user", user);
        return "edit-user";
    }

    @PostMapping("/update-user")
    public String updateUser(@RequestParam String id,
                             @RequestParam String name,
                             @RequestParam String phone,
                             @RequestParam String password,
                             @RequestParam(required = false, defaultValue = "USER") String role,
                             HttpSession session) {
        String sessionRole = (String) session.getAttribute("loggedInUserRole");
        if (!"ADMIN".equals(sessionRole)) {
            return "redirect:/profile";
        }
        User user = new User(id, name, phone, password);
        user.setRole(role);
        userService.updateUser(user);
        return "redirect:/view-users";
    }

    // ─── Admin: Delete user ───────────────────────────────────────
    @GetMapping("/delete-user/{id}")
    public String deleteUser(@PathVariable String id, HttpSession session) {
        String role = (String) session.getAttribute("loggedInUserRole");
        if (!"ADMIN".equals(role)) {
            return "redirect:/profile";
        }

        String loggedInId = (String) session.getAttribute("loggedInUserId");
        if (loggedInId != null && loggedInId.equals(id)) {
            return "redirect:/view-users?error=cannot-delete-self";
        }

        userService.deleteUser(id);
        return "redirect:/view-users";
    }
}
