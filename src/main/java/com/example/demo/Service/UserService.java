package com.example.demo.Service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import com.example.demo.Entity.User;
import com.example.demo.Repository.UserRepository;

import jakarta.servlet.http.HttpSession;

@Service
public class UserService {

	static int count = 0;

	
	// USERREO OBJECT
	
	@Autowired
	UserRepository userrepo;
	
	
	//SIGNUP LOGIC
	
	public String signup(User u)
	{

		if (u.getEmail() == null || u.getPassword() == null) {
			return "signup";
		}
		
	
		
		
		// TO CHECK USER ALREADY THERE
		User dbUser = userrepo.findByEmail(u.getEmail());
		if(dbUser!=null)
		{
			return "login";
		}
		
		
		userrepo.save(u);
		return "login";	
	}
	
	
	
	//LOGIN LOGIC
	
	public String login(User u, Model loginM, HttpSession session)
	{
	    User dbUser = userrepo.findByEmail(u.getEmail());

	    if (dbUser == null)
	    {
	        loginM.addAttribute("msg", "User not found");
	        return "signup";
	    }

	    if (u.getPassword().equals(dbUser.getPassword()))
	    {
	        dbUser.setLastLogin(LocalDateTime.now());
	        userrepo.save(dbUser);

	        // 🔥 VERY IMPORTANT LINE
	        session.setAttribute("loggedInUser", dbUser);

	        return "redirect:/home"; // better than "home"
	    }
	    else
	    {
	        count++;

	        if (count >= 3) {
	            loginM.addAttribute("msg", "Account locked!");
	        } else {
	            loginM.addAttribute("msg", "Wrong password! Attempts left: " + (3 - count));
	        }

	        return "login";
	    }
	}
	
}
	