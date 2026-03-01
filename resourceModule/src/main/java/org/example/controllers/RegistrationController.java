package org.example.controllers;

import org.example.models.RegistrationForm;
import org.example.repositories.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/register")
public class RegistrationController {

    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;

    public RegistrationController(UserRepository userRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping
    public String register() {
        return "registration";
    }

    @PostMapping
    // здесь не исползуется ModelAttribute, так как после отработки запоминать заполненные данные не нужно
    public String processRegistration(RegistrationForm form,
                                      Errors errors) {
        if (errors.hasErrors()) {
            return "registration";
        }
        userRepo.save(form.toUser(passwordEncoder));
        return"redirect:/login";
    }
}
