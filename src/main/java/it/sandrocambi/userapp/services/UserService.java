package it.sandrocambi.userapp.services;

import java.util.List;

import it.sandrocambi.userapp.domain.Result;
import it.sandrocambi.userapp.domain.User;

public interface UserService {
	
	// SELECT
	public User findById(long userId);
	
	public List<User> findAllUsers();
	
	// INSERT
	public Result addUser(User user);
	
	// UPDATE
	public Result updateUser(User user);
	
	// DELETE
	public Result cancelUser(long id);
	
	// SELECT-Nome
	public List<User> findUserByName(String nome, String cognome);

}
