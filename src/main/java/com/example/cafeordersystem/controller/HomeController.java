package com.example.cafeordersystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.cafeordersystem.service.UserService;

@Controller
public class HomeController {

    private final UserService userService;

    public HomeController(UserService userService) {

        this.userService = userService;
    }

    @GetMapping("/")
    public String index(Model model) {

        model.addAttribute(
                "siteName",
                "My Café Online"
        );

        model.addAttribute(
                "message",
                "オンラインカフェへようこそ！"
        );

        model.addAttribute(
                "userCount",
                userService.getUserCount()
        );

        model.addAttribute(
                "customerCount",
                userService.getCustomerCount()
        );

        model.addAttribute(
                "adminCount",
                userService.getAdminCount()
        );

        return "index";
    }
}