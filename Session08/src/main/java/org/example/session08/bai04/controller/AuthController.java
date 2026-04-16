package org.example.session08.bai04.controller;

import jakarta.validation.Valid;
import org.example.session08.bai04.dto.RegisterDto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/auth")
public class AuthController {

    @GetMapping("/register")
    public String showForm(Model model) {
        model.addAttribute("user", new RegisterDto());
        return "register";
    }

    @PostMapping("/register")
    public String register(
            @Valid @ModelAttribute("user") RegisterDto dto,
            BindingResult result) {

        if (result.hasErrors()) {
            return "register";
        }

        return "success";
    }
}