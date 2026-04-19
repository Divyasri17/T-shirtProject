package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.Entity.User;
import com.example.demo.Service.UserService;



@Controller
public class SignupController {

    @Autowired
    UserService userserv;

    // 👉 open signup page
    @GetMapping("/signup")
    public String signupPage() {
        return "signup";
    }

    // 👉 handle form submit
    @PostMapping("/signup")
    public String signup(User u) {
        return userserv.signup(u);
    }
}