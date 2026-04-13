package com.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
	
	@Bean
	public SecurityFilterChain createObject(HttpSecurity http)throws Exception {
		
		
		
		http
		.csrf(csrf->csrf.disable())
		.authorizeHttpRequests(auth ->
		auth
		.requestMatchers("/login", "/register").permitAll()
		.requestMatchers("/addemployee", "/deleteempbyid","/updateemp").permitAll()
		.requestMatchers("/findallemployees","/findByFirstname","/findByLastname", "/findByDepartment","/findByDesignation","/findempbyid").permitAll()
		.anyRequest().authenticated()
		)
		.formLogin(form->form.loginPage("/userregister"));
		
		return http.build();
		
		
		
	}
	
	@Bean
	public PasswordEncoder createobject() {
		 BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();  // this is a child class of PasswordEncoder, using this class we create object
		                                                           //of that class to access encoder method for making unreadable password format.
		 return encoder;
	}
	

}
