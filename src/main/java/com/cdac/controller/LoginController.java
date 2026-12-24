package com.cdac.controller;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.cdac.dao.UserDAO;
import com.cdac.model.User;


@Controller
public class LoginController {

    @Autowired
    private UserDAO userDao;

    @GetMapping("/Login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/Login")
    public String login(
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        User user = userDao.loginUser(username, password);

        if (user == null) {

            redirectAttributes.addFlashAttribute(
                "error", "Invalid username or password!"
            );

            return "redirect:/Login";
        }

        session.setAttribute("loggedUser", user);

        if ("ROLE_ADMIN".equals(user.getRole())) {

            redirectAttributes.addFlashAttribute(
                "success", "Admin login successful!"
            );

            return "redirect:/Admin/Dashboard";
        }

        else if ("ROLE_STUDENT".equals(user.getRole())) {

            redirectAttributes.addFlashAttribute(
                "success", "Student login successful!"
            );

            return "redirect:/Student/Dashboard";
        }

        session.invalidate();

        redirectAttributes.addFlashAttribute(
            "error", "Invalid user role!"
        );

        return "redirect:/Login";
    }

    @GetMapping("/Logout")
    public String logout(
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        session.invalidate();

        redirectAttributes.addFlashAttribute(
            "success", "You have logged out successfully!"
        );

        return "redirect:/Login";
    }
}