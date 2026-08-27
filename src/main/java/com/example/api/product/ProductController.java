package com.example.api.product;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.regex.Pattern;

@RestController
@RequestMapping("/api/products")
class ProductController {

	private static final Pattern VALID_ID_PATTERN = Pattern.compile("^[0-9]+$");

	private final ProductService productService;

	ProductController(ProductService productService) {
		this.productService = productService;
	}

	@GetMapping("/{id}")
	public ProductResponse getProduct(@PathVariable String id) {
		if (!VALID_ID_PATTERN.matcher(id).matches()) {
			throw new InvalidProductIdException(id);
		}
		return productService.getProductById(id);
	}

}
