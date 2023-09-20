package it.sandrocambi.userapp.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import it.sandrocambi.userapp.domain.Result;
import it.sandrocambi.userapp.domain.User;
import it.sandrocambi.userapp.services.UserService;

@RestController
@RequestMapping("/anagrafica")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@GetMapping("/hello")
	public String hello() {
		return "HELLO WORLD";
	}
	
	@GetMapping("/users")
	public List<User> getUsers() {
		return userService.findAllUsers();
	}
	
	@GetMapping("/user/{id}")
	public User getUserById(@PathVariable("id") long userId) {
		return userService.findById(userId);
	}
	
	@PostMapping("/addUser")
	public Result addUser(@RequestBody User user) {
		return userService.addUser(user);
	}
	
	

}
