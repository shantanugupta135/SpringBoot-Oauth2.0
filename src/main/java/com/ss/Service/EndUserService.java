package com.ss.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.ss.Entity.User;
import com.ss.Repository.UserRepository;

@Service
public class EndUserService implements UserDetailsService {
	
	@Autowired
	private UserRepository userRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		User dbUser = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User Not Found"));
		System.out.println("Loaded user: " + dbUser.getUsername() + " with role: " + dbUser.getRole());

		return org.springframework.security.core.userdetails.User.withUsername(dbUser.getUsername())
															.password(dbUser.getPassword())
																	.roles(dbUser.getRole())
																	
																	.build();
	}

}
