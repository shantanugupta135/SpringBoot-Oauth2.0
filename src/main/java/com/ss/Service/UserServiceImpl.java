package com.ss.Service;

import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ss.DTO.RegisterDTO;
import com.ss.Entity.User;
import com.ss.Repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {
	@Autowired
	private UserRepository userRepository;

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Override
	public ResponseEntity<String> register(RegisterDTO registerDTO) {
		Optional<User> userOptional = userRepository.findByUsername(registerDTO.getUsername());
		if (userOptional.isPresent()) {
			return ResponseEntity.badRequest().body("Username already exists");
		} else {
			registerDTO.setPassword(passwordEncoder.encode(registerDTO.getPassword()));
			User user = new User();
			BeanUtils.copyProperties(registerDTO, user);
			userRepository.save(user);
			return ResponseEntity.status(HttpStatus.CREATED).body("user registered with un : " + user.getUsername());
		}
	}

	@Override
	public ResponseEntity<String> login(RegisterDTO registerDTO) {
		UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
				registerDTO.getUsername(), registerDTO.getPassword());

		Authentication authentication = authenticationManager.authenticate(authenticationToken);

		if (authentication.isAuthenticated()) {
			return ResponseEntity.ok("Login successful for user: " + registerDTO.getUsername());
		}

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid username or password");
	}
}
