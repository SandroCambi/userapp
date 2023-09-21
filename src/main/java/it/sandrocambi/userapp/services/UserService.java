package it.sandrocambi.userapp.services;

import java.util.List;

import it.sandrocambi.userapp.domain.User;

public interface UserService {
	
	// SELECT
	public User findById(long userId);
	
	public List<User> findAllUsers();
	
	// INSERT
	public void addUser(User user);
	
	// UPDATE
	public void updateUser(User user);
	
	// DELETE
	public void cancelUser(long userId);
	
	// SELECT-NomeCognome
	public List<User> findUsersByNameOrSurname(String nome, String cognome);

}
