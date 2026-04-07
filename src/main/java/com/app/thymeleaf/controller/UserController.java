package com.app.thymeleaf.controller;

import java.util.*;

import com.app.thymeleaf.model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class UserController {
    @GetMapping("/variable-expression")
    public String ve(Model model) {
        User u = new User("Vishal", "vishal2537.be22@chitkara.edu.in", "Student", "Male");
        model.addAttribute("user", u);
        return "variable-expression";
    }

    @GetMapping("/selection-expression")
    public String se(Model model) {
        User u = new User("Vishal", "vishal2537.be22@chitkara.edu.in", "Student", "Male");
        model.addAttribute("user", u);
        return "selection-expression";
    }

    @GetMapping("/message-expression")
    public String me() {
        return "message-expression";
    }

    @GetMapping("/link-expression")
    public String le(Model model) {
//        model.addAttribute("id", 1);
        return "link-expression";
    }

    @GetMapping("/fragment-expression")
    public String fe() {
        return "fragment-expression";
    }

    @GetMapping("/if-unless")
    public String iu(Model m) {
        User u = new User("Admin", "admin@gmail.com", "Admin", "Male");
        User u1 = new User("Vishal", "admin@gmail.com", "Student", "Male");
        List<User> li = new ArrayList<>();
        li.add(u);
        li.add(u1);
        m.addAttribute("users", li);
        return "if-unless";
    }
}
