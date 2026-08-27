package com.example.api.product;

public class InvalidProductIdException extends RuntimeException {

	public InvalidProductIdException(String id) {
		super("Invalid product id: " + id);
	}

}
