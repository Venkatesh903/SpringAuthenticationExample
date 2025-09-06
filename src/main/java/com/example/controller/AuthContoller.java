package com.example.controller;
import com.example.entity.*;
import com.example.repository.*;
import com.example.service.*;
import com.example.response.*;
import com.example.dto.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RequestMapping("/auth")
@RestController
public class AuthContoller {
	private final JwtService jwtService;
	private final AuthenticationService authService;
	public AuthContoller(JwtService jwtService, AuthenticationService authService) {
		this.jwtService = jwtService;
		this.authService = authService;
		
	}
	@PostMapping("/signup")
    public ResponseEntity<User> register(@RequestBody RegisterUser registerUserDto) {
        User registeredUser = authService.signup(registerUserDto);

        return ResponseEntity.ok(registeredUser);
    }
	@PostMapping("/login")
    public ResponseEntity<Login> authenticate(@RequestBody LoginUser loginUserDto) {
        User authenticatedUser = authService.signin(loginUserDto);

        String jwtToken = jwtService.generateToken(authenticatedUser);

        Login loginResponse = new Login().setToken(jwtToken).setExpiresIn(jwtService.getExpirationTime());

        return ResponseEntity.ok(loginResponse);
    }
	

}
