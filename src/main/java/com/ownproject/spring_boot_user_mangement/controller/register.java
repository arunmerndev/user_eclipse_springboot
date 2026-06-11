package com.ownproject.spring_boot_user_mangement.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ownproject.spring_boot_user_mangement.Repository.UserRepository;
import com.ownproject.spring_boot_user_mangement.entitymodel.UserEntity;
import com.ownproject.spring_boot_user_mangement.exceptions.ResourceNotFoundException;



@RestController
@RequestMapping("/api/users")
public class register {

	@Autowired
	public UserRepository userRepository;
	
	@PostMapping
	public UserEntity createUser(@RequestBody UserEntity user) {
		return userRepository.save(user);
	}
	
	@GetMapping
	public List<UserEntity> getAllUsers(){
		return userRepository.findAll();
	}
	
	@GetMapping("/{id}")
	public UserEntity getUserById(@PathVariable Long id) {
		return userRepository.findById(id). orElseThrow(() -> new ResourceNotFoundException("User not found this id:"+id));
	}
	
	@PutMapping("/{id}")
	public UserEntity updateUser(@PathVariable Long id, @RequestBody UserEntity user) {
		UserEntity userData = userRepository.findById(id). orElseThrow(() -> new ResourceNotFoundException("User not found this id:"+id));
		
		userData.setName(user.getName());
		userData.setMobile_no(user.getMobile_no());
		userData.setPassword(user.getPassword());
		return userRepository.save(userData);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteUser(@PathVariable Long id){
		UserEntity userData = userRepository.findById(id). orElseThrow(() -> new ResourceNotFoundException("User not found this id:"+id));
		userRepository.delete(userData);
		return ResponseEntity.ok().build();
	}
}