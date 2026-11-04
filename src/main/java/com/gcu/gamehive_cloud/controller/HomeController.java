package com.gcu.gamehive_cloud.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

// Sends the user to the root URL (/) to the product page
@Controller
public class HomeController {

	@GetMapping("/")
	public String Home()
	{
		return "redirect:/products";
	}
}
