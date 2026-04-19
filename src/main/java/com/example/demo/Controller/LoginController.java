package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.Entity.User;
import com.example.demo.Service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {

	@Autowired
	UserService userserv;
	
	@GetMapping("/login")
	public String showLoginPage() 
	{
       return "login";
	}
	
	@PostMapping("/login")
	public String Login(User u, Model m, HttpSession session)
	{
	    return userserv.login(u, m, session);
	}
	
	@GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate(); // ✅ logout

        return "redirect:/login";
    }
}
