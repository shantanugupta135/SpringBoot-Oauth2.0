package com.ss.Service;

import org.springframework.http.ResponseEntity;

import com.ss.DTO.RegisterDTO;

public interface UserService  {

	ResponseEntity<String> register(RegisterDTO registerDTO);

	ResponseEntity<String> login(RegisterDTO registerDTO);

}
