package com.example.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import com.example.entity.*;
import com.example.service.*;


@RequestMapping("/users")
@RestController
public class UserController {
	@Autowired
	public UserService userservice;
	
	@GetMapping
    public ResponseEntity<List<User>> allUsers() {
        List <User> users = userservice.allUsers();

        return ResponseEntity.ok(users);
    }
	 @GetMapping("/me")
	    public ResponseEntity<User> authenticatedUser() {
	        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

	        User currentUser = (User) authentication.getPrincipal();

	        return ResponseEntity.ok(currentUser);
	    }

}
