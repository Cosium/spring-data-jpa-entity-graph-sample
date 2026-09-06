package com.cosium.spring_data_jpa_entity_graph_sample.controller;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.StreamSupport;

import com.cosium.spring_data_jpa_entity_graph_sample.model.Product;
import com.cosium.spring_data_jpa_entity_graph_sample.model.ProductRepresentation;
import com.cosium.spring_data_jpa_entity_graph_sample.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * @author Réda Housni Alaoui
 */
@Controller
@RequestMapping("/products")
public class ProductController {

	private final ProductService service;

	public ProductController(ProductService service) {
		this.service = service;
	}

	@GetMapping
	public ResponseEntity<List<ProductRepresentation>> list(@RequestParam(name = "with_brand", required = false, defaultValue = "false") boolean withBrand) {
		Iterable<Product> products = service.findAll(withBrand);
		return ResponseEntity.ok(StreamSupport.stream(products.spliterator(), false)
				.map(product -> new ProductRepresentation(product, withBrand))
				.toList());
	}

	@GetMapping("/{id}")
	public ResponseEntity<ProductRepresentation> findById(@PathVariable("id") long id) {
		return ResponseEntity.ok(new ProductRepresentation(service.findById(id), true));
	}

	@GetMapping("/{id}/detailed")
	public ResponseEntity<ProductRepresentation> findDetailed(@PathVariable("id") long id) {
		return ResponseEntity.ok(new ProductRepresentation(service.findDetailed(id), true));
	}

	@ExceptionHandler(NoSuchElementException.class)
	public ResponseEntity<Void> handleNotFound() {
		return ResponseEntity.notFound().build();
	}
}
