package com.healthcare.appointment.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {

    @GetMapping("/")
    public String login() {
        return "login.html";
    }
    
    @GetMapping("/dashboard")
    public String dashboard() {
        return "index.html";
    }
}