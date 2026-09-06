package com.cosium.spring_data_jpa_entity_graph_sample.repository;

import com.cosium.spring_data_jpa_entity_graph_sample.model.Brand;
import org.springframework.data.repository.CrudRepository;

/**
 * @author Réda Housni Alaoui
 */
public interface BrandRepository extends CrudRepository<Brand, Long> {
}
