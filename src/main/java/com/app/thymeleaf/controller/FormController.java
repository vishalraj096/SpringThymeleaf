package com.app.thymeleaf.controller;

import java.util.*;

import com.app.thymeleaf.model.UserForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class FormController {
    @GetMapping("/register")
    public String userRegistrationPage(Model m) {
        UserForm uf = new UserForm();
        m.addAttribute("userForm", uf);
        List<String> listProfession = Arrays.asList("Developer", "Tester", "Architect");
        m.addAttribute("listProfession", listProfession);
        return "register-form";
    }

    @PostMapping("/register/save")
    public String submitForm(Model m, @ModelAttribute("userForm") UserForm uf) {
        m.addAttribute("userForm", uf);
        return "register-success";
    }
}
