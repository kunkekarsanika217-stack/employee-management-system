package com.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.DTO.UserDTO;
import com.Entity.User;
import com.Repository.UserRepository;


@Service
public class UserService {
	
	@Autowired
	UserRepository uresp;
	
	@Autowired 
	PasswordEncoder encoder;
	public String register(User u) {
		
		User existinguser= uresp.findByUsername(u.getUsername());
		
	//	User  existuid=uresp.findById(u.getId());
		User existempid=uresp.findByEmpid(u.getEmpid());
		
		if(existempid!=null) {
			return "You are already register, Please go to login page";
		
		}
		else if(existinguser==null) {
			
			// code to convert password to unreadable format.
			String encryptpass=encoder.encode(u.getPass());  // to get password and make unreadable format using encoder method
			u.setPass(encryptpass);   // then again set password after make that unreadable format.
			
			String encryptconfirmpass=encoder.encode(u.getConfirmpass());
			u.setConfirmpass(encryptconfirmpass);
			
			uresp.save(u);
			return "Registration successful";
		}
		else {
			return "This username is already exists please use another one";
		}
	}
	
	//login 
	
	public User login(UserDTO userdto) {
		
	User existinguser=uresp.findByUsername(userdto.getUsername());
	
	
				if(existinguser==null) {
					return null;
				}
				else {
					
					//matches() methods it compare the user entered password and stored database password which is in unreadable format.
					if(encoder.matches(userdto.getPass(), existinguser.getPass())){  
						return existinguser;
					}
					else {
						return null;
					}
				}
	}

}
