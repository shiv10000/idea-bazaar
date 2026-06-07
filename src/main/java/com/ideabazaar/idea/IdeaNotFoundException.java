package com.ideabazaar.idea;

public class IdeaNotFoundException extends RuntimeException {

	public IdeaNotFoundException(Long id) {
		super("Idea not found with id: " + id);
	}
}
