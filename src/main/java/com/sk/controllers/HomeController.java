package com.sk.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {

    @GetMapping({"","/"})
    public String home()
    {
        return  "index";
    }

    @RequestMapping("/contact")
    public String contact()
    {
        return  "home";
    }
}
