package com.cosium.spring_data_jpa_entity_graph_sample.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest
class ProductControllerTest {

	@Autowired
	private WebApplicationContext wac;

	private static MockMvc mockMvc;

	@BeforeAll
	static void setUp(@Autowired WebApplicationContext wac) {
		mockMvc = MockMvcBuilders.webAppContextSetup(wac).build();
	}

	@Test
	void listWithoutBrand() throws Exception {
		mockMvc.perform(get("/products"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$").isArray())
				.andExpect(jsonPath("$.length()").value(6))
				.andExpect(jsonPath("$[0].brandName").value("Not loaded"));
	}

	@Test
	void listWithBrand() throws Exception {
		mockMvc.perform(get("/products").param("with_brand", "true"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$").isArray())
				.andExpect(jsonPath("$.length()").value(6))
				.andExpect(jsonPath("$[0].brandName").value("Tesla"));
	}

	@Test
	void findById() throws Exception {
		mockMvc.perform(get("/products/1"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(1))
				.andExpect(jsonPath("$.name").isNotEmpty())
				.andExpect(jsonPath("$.brandName").isNotEmpty());
	}

	@Test
	void findByIdNotFound() throws Exception {
		mockMvc.perform(get("/products/999"))
				.andExpect(status().isNotFound());
	}

	@Test
	void findDetailed() throws Exception {
		mockMvc.perform(get("/products/1/detailed"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(1))
				.andExpect(jsonPath("$.name").isNotEmpty())
				.andExpect(jsonPath("$.brandName").isNotEmpty());
	}

	@Test
	void findDetailedNotFound() throws Exception {
		mockMvc.perform(get("/products/999/detailed"))
				.andExpect(status().isNotFound());
	}
}
