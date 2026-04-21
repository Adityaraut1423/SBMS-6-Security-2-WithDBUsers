package com.aditya.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.aditya.entity.User;
import com.aditya.repository.UserRepository;
import org.springframework.stereotype.Service;   // ✅ REQUIRED

	

	@Service   // ✅ THIS WAS MISSING
	public class CustomUserDetailsService implements UserDetailsService {

	    @Autowired
	    UserRepository repository;

	    @Override
	    public UserDetails loadUserByUsername(String username)throws UsernameNotFoundException {

	        Optional<User> byUsername = repository.findByUsername(username);

	        if (byUsername.isPresent()) {
	            User user = byUsername.get();

	            return org.springframework.security.core.userdetails.User
	                    .withUsername(user.getUsername())
	                    .password(user.getPassword())
	                    .roles(user.getRole())
	                    .build();
	        } else {
	            throw new UsernameNotFoundException("User Not Found");
	        }
	    }
	}


	
//	@Autowired
//	UserRepository repository;
//
//	@Override
//	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException
//	{
//			
//	   Optional<User> byUsername = repository.findByUsername(username);
//		//DB user give to the spring security
//	   
//	   if(byUsername.isPresent())
//	   {
//	   User user = byUsername.get();
//	   
//	   return org.springframework.security.core.userdetails.User
//			   .withUsername(user.getUsername())
//			   .password(user.getPassword())
//			   .roles(user.getRole()).build();
//	   }
//	   else
//	   {
//		   throw new UsernameNotFoundException("User Not Found");
//	   }
//	   
//	}
//
//}
