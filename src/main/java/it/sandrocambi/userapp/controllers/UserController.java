package it.sandrocambi.userapp.controllers;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import it.sandrocambi.userapp.domain.Result;
import it.sandrocambi.userapp.domain.User;
import it.sandrocambi.userapp.services.UserService;

@RestController
@RequestMapping("/anagrafica")
public class UserController {
	
	private static final Logger LOG = LoggerFactory.getLogger(UserController.class);
	
	@Autowired
	private UserService userService;
	
	@GetMapping("/status")
	public ResponseEntity<Result> getStatus() {
		Result healthResult = new Result("OK", "Service is up and running");
		return new ResponseEntity<>(healthResult, HttpStatus.OK);
	}
	
	@GetMapping("/users")
	public List<User> getUsers() {
		LOG.info("Retrieve all Users");
		return userService.findAllUsers();
	}
	
	@GetMapping("/user/{id}")
	public User getUserById(@PathVariable("id") long userId) {
		LOG.info(String.format("Retrieve User: %d", userId));
		return userService.findById(userId);
	}
	
	@PostMapping("/addUser")
	public Result addUser(@RequestBody User user) {
		LOG.info(String.format("Insert User: %s", user));
		userService.addUser(user);
		return new Result("OK", String.format("User ID = %s added successfully", user.getUserId()));
	}
	
	@PutMapping("/updateUser")
	public Result updateUser(@RequestBody User user) {
		LOG.info(String.format("Update User: %d", user.getUserId()));
		LOG.info(String.format("User new values: %s", user));
		userService.updateUser(user);
		return new Result("OK", String.format("User ID = %s updated successfully", user.getUserId()));
	}
	
	@DeleteMapping("/deleteUser/{id}")
	public Result deleteUser(@PathVariable("id") long userId) {
		LOG.info(String.format("Delete User: %d", userId));
		userService.cancelUser(userId);
		return new Result("OK", String.format("User ID = %s deleted successfully", userId));
	}
	
	@GetMapping("/users/search")
	public List<User> getUsersByNameOrSurname(@RequestParam(required = false) String name, @RequestParam(required = false) String surname) {
		LOG.info(String.format("Retrieve Users with filters: Name = %s and Surname = %s", name, surname));
		return userService.findUsersByNameOrSurname(name, surname);
	}

}
