package com.example.api.product;

import com.example.api.TestcontainersConfiguration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
class ProductControllerIntegrationTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ProductRepository productRepository;

	@BeforeEach
	void setUp() {
		productRepository.deleteAll();
		productRepository.save(new Product("12345", "Sample Product", new BigDecimal("19.99")));
	}

	@Test
	void getProductByValidId_returnsOk() throws Exception {
		mockMvc.perform(get("/api/products/{id}", "12345"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.id").value("12345"))
			.andExpect(jsonPath("$.name").value("Sample Product"))
			.andExpect(jsonPath("$.price").value(19.99));
	}

	@Test
	void getProductByInvalidId_returnsNotFound() throws Exception {
		mockMvc.perform(get("/api/products/{id}", "99999"))
			.andExpect(status().isNotFound());
	}

	@Test
	void getProductWithMalformedId_returnsBadRequest() throws Exception {
		mockMvc.perform(get("/api/products/{id}", "abcde"))
			.andExpect(status().isBadRequest());
	}

}
