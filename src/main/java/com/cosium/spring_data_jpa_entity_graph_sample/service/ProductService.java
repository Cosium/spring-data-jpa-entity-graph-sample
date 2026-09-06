package com.cosium.spring_data_jpa_entity_graph_sample.service;

import com.cosium.spring.data.jpa.entity.graph.domain2.DynamicEntityGraph;
import com.cosium.spring.data.jpa.entity.graph.domain2.EntityGraph;
import com.cosium.spring.data.jpa.entity.graph.domain2.EntityGraphPart;
import com.cosium.spring.data.jpa.entity.graph.domain2.NamedEntityGraph;
import com.cosium.spring_data_jpa_entity_graph_sample.model.Product;
import com.cosium.spring_data_jpa_entity_graph_sample.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class ProductService {
  private final ProductRepository repository;

  public ProductService(ProductRepository repository) {
    this.repository = repository;
  }

  public Iterable<Product> findAll(boolean withBrand) {
    if (withBrand) {
      return repository.findAll(NamedEntityGraph.loading(Product.WITH_BRAND_EG));
    }
    return repository.findAll();
  }

  public Product findById(long id) {
    return repository.findById(id, NamedEntityGraph.loading(Product.WITH_BRAND_EG)).orElseThrow();
  }

  public Product findDetailed(long id) {
    EntityGraphPart brandFragment = EntityGraphPart.of("brand").build();
    EntityGraph graph = DynamicEntityGraph.loading().include(brandFragment).build()
        .merge(NamedEntityGraph.loading(Product.WITH_BRAND_EG));
    return repository.findById(id, graph).orElseThrow();
  }
}
