package com.app.thymeleaf.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloWorldController {
    @GetMapping("/helloworld")
    public String helloWorld(Model m) {
        m.addAttribute("message", "Hello World");
        return "hello-world";
    }
}
