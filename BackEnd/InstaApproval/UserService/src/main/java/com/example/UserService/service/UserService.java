package com.example.UserService.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.UserService.model.User;
import com.example.UserService.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	@Autowired
	private UserRepository userRepository;
	
	public List<User> getUser()
	{
		return userRepository.findAll();
	}
	
	public Optional<User> getUserById(Long id)
	{
		return userRepository.findById(id);
	}
	
	public User addUser(User user)
	{
		return userRepository.save(user);
	}
	
	public User updateUser(Long id,User user)
	{
		User use=userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found by id "+id));
		use.setUsername(user.getUsername());
		use.setEmail(user.getEmail());
		use.setPassword(passwordEncoder.encode(user.getPassword()));
		use.setAddress(user.getAddress());
		use.setRole(user.getRole());
		
		return userRepository.save(use);
	}
	public void deleteUser(Long id)
	{
		userRepository.deleteById(id);
	}

	public Optional<User> findByUsername(String name) {
		return userRepository.findByUsername(name);
	}
}