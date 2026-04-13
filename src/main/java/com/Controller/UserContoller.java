package com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.DTO.UserDTO;
import com.Entity.User;
import com.Service.UserService;

@RestController
@CrossOrigin
public class UserContoller {

	@Autowired 
	UserService userv;
	
	@PostMapping("/register")
	public String register(@RequestBody User u) {
		return userv.register(u);
		
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody UserDTO userdto){
		
		
		if(userdto.getUsername().equals("Sanika") && userdto.getPass().equals("Sanika@1010")) {
			
			User adminuser=new User();
			adminuser.setRole("admin");
			adminuser.setUsername("Sanika Kunkekar");
			return ResponseEntity.ok(adminuser);
			
		}
		
	else {
		User existinguser=userv.login(userdto);
		if(existinguser!=null) {
			return ResponseEntity.ok(existinguser);
		}
		else {
			return ResponseEntity
					.status(HttpStatus.UNAUTHORIZED)
					.body("Invalid Password or User name");
		}
	}
	}
	
}
