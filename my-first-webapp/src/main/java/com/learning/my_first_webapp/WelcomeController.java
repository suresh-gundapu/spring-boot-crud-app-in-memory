package com.learning.my_first_webapp;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WelcomeController {
	
	@GetMapping("/home")
	
	public String showWelcomePage(Model model) {
		
		model.addAttribute("userName", "Suresh");
		
		return "welcome-page";
	}

}
