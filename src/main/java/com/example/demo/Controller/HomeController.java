package com.example.demo.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.Entity.User;

import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {

	
	
	@GetMapping("/home")
	public String home(HttpSession session, Model model) {

	    User user = (User) session.getAttribute("loggedInUser");

	    if (user != null) {
	        model.addAttribute("username", user.getName()); // 🔥 add this
	    }

	    return "home";
	}
}
