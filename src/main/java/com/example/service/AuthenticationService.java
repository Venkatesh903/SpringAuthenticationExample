package com.example.service;
import com.example.dto.*;
import com.example.entity.*;
import com.example.repository.*;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class AuthenticationService {
	
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    public AuthenticationService(
            UserRepository userRepository,
            AuthenticationManager authenticationManager,
            PasswordEncoder passwordEncoder
        ) {
            this.authenticationManager = authenticationManager;
            this.userRepository = userRepository;
            this.passwordEncoder = passwordEncoder;
        }
    
    public User signin(LoginUser user) {
    	authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getEmail(),user.getPassword()));
    	return userRepository.findByEmail(user.getEmail()).orElseThrow();
    }
    
    public User signup(RegisterUser register) {
        var user = new User()
            .setFullName(register.getFullName())
            .setEmail(register.getEmail())
            .setPassword(passwordEncoder.encode(register.getPassword()));

        return userRepository.save(user);
    }
    
    public List<User> allUsers() {
        List<User> users = new ArrayList<>();
        userRepository.findAll().forEach(users::add);
        return users;
    }

}
