package com.aditya.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class WelcomeRestController {
	
	//EveryOne without authentication
		@GetMapping("/welcome")
		public String welcome()
		{
			return "Welcome Dude";
		}

		@GetMapping("/admin")
		public String admin()
		{
			return " welcome Admin";
		}
		
		@GetMapping("/user")
		public String user()
		{
			return " welcome User";
		}
		
		@GetMapping("/contact")
		public String contact()
		{
			return "+91 9561453781";
		}
}
