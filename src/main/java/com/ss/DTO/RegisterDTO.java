package com.ss.DTO;

import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterDTO {
	@Column(unique = true)
	private String username;

	private String password;

	private String Role;


}
