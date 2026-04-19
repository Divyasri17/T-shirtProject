package com.example.demo.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class help {

	
	@GetMapping("/help")
	public String htmlpage()
	{
		return "try";
	}
	
	
}
