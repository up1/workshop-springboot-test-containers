package com.example.api.product;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductController.class)
class ProductControllerWebMvcTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private ProductService productService;

	@Test
	void getProductById_whenServiceFailsUnexpectedly_returnsInternalServerError() throws Exception {
		given(productService.getProductById("12345")).willThrow(new RuntimeException("Database error"));

		mockMvc.perform(get("/api/products/{id}", "12345"))
			.andExpect(status().isInternalServerError());
	}

}
