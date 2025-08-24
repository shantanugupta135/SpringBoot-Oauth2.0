package com.ss.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ss.DTO.RegisterDTO;
import com.ss.Service.UserService;

@RestController
public class UserController {
	
	@Autowired
	private UserService userService;

	@GetMapping("/admin")
	public String admin() {
		return "Hi from ADMIN!!!!!!";
	}

	@GetMapping("/user")
	public String user() {
		return "Hi From USER!!!!!!!";
		System.out.println("Hello");
	}
	
	@PostMapping("/register")
	public ResponseEntity<String> register(@RequestBody RegisterDTO registerDTO) {
		return userService.register(registerDTO);
	}
	
	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody RegisterDTO registerDTO) {
		return userService.login(registerDTO);
	}

}
