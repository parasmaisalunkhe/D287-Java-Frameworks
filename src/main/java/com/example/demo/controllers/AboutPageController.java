package com.example.demo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AboutPageController {
    @GetMapping("/aboutpage.html")
    public String showAboutPagePart(){
        return "aboutpage.html";
    }
}
