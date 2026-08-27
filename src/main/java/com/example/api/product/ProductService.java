package com.example.api.product;

import org.springframework.stereotype.Service;

@Service
class ProductService {

	private final ProductRepository productRepository;

	ProductService(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}

	public ProductResponse getProductById(String id) {
		Product product = productRepository.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
		return ProductResponse.from(product);
	}

}
