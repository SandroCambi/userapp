package it.sandrocambi.userapp.exceptions;

public class EmptyRequestException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public EmptyRequestException() {

	    super("Empty request - It has no body");
	}
}
