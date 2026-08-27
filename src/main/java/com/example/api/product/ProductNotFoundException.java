package com.example.api.product;

public class ProductNotFoundException extends RuntimeException {

	public ProductNotFoundException(String id) {
		super("Product not found: " + id);
	}

}
