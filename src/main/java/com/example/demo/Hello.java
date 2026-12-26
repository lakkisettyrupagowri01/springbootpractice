package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Hello {
	@GetMapping("/call")
	public String hello()
	{
		return "wish";
	}

}
