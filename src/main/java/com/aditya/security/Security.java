package com.aditya.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.aditya.service.CustomUserDetailsService;

@Configuration
@EnableWebSecurity
public class Security {
	
	@Autowired
	CustomUserDetailsService customUserDetailsService;
	
	@Bean
	public BCryptPasswordEncoder encoder()
	{
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public DaoAuthenticationProvider authenticationManager()
	{
		DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider(customUserDetailsService);
		
		authProvider.setPasswordEncoder(encoder());
		
		return authProvider;
	}
	
	@Bean
	public SecurityFilterChain manageSecurity(HttpSecurity http)
	{
		http.csrf(csrf->csrf.disable());
		http.authorizeHttpRequests(auth->{	
			auth.requestMatchers("/admin").hasRole("ADMIN");
			auth.requestMatchers("/user").hasRole("USER");
			auth.requestMatchers("/contact").hasAnyRole("ADMIN","USER");
			auth.requestMatchers("/createuser","/welcome").permitAll().anyRequest().authenticated();
			
		}).httpBasic(Customizer.withDefaults()).formLogin(form->form.permitAll());  // For Postman Authentication
		
		return http.build();
	}

}
