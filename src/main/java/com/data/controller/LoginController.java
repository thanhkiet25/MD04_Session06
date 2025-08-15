package com.data.controller;

import com.data.model.Customer;
import com.data.model.Role;
import com.data.model.UserSession;
import com.data.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class LoginController {
    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public String login(Model model) {
        return "login";
    }

    @PostMapping("/login")
    public String login(Model model, String userName, String passWord, RedirectAttributes redirectAttributes) {
        Customer customer = userService.login(userName, passWord);
        if (customer != null) {
            UserSession.customer = customer;
            redirectAttributes.addFlashAttribute("message", "Login success");
            if (customer.getRole() == Role.ADMIN) {
                return "redirect:/admin";
            } else if (customer.getRole() == Role.USER) {
                return "redirect:/";
            }
        }
        model.addAttribute("message", "Login failed");
        return "login";
    }
}
