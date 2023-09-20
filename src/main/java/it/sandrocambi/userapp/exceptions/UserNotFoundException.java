package it.sandrocambi.userapp.exceptions;

public class UserNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public UserNotFoundException(Long id) {

	    super(String.format("User with ID %d not found", id));
	}
}
