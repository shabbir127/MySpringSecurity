package com.sk.controllers;

import com.sk.models.RegisterDto;
import com.sk.repositories.AppUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

public class AccountController {

    @Autowired
    private AppUserRepository repo;

    @GetMapping("/register")
    public String register(Model model)
    {
        RegisterDto registerDto=new RegisterDto();
        model.addAttribute(registerDto);
        return "register";
    }

}
