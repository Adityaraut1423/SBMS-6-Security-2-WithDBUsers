package com.aditya.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.aditya.entity.User;
import com.aditya.repository.UserRepository;


@org.springframework.web.bind.annotation.RestController
public class RestController {
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	BCryptPasswordEncoder encoder;
	
	@PostMapping("/createuser")
	public ResponseEntity<User> createUser(@RequestBody User user)
	{
		user.setPassword(encoder.encode(user.getPassword()));
		
		if(user.getUsername().startsWith("Aadi"))
		{
		     user.setRole("ADMIN");
		}
		else
		{
			user.setRole("USER");
		}
			
		User saveduser = userRepository.save(user);
		
		return new ResponseEntity<User>(saveduser,HttpStatus.CREATED);
	}

}
