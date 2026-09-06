package com.cosium.spring_data_jpa_entity_graph_sample.model;

public record ProductRepresentation(long id, String name, String brandName) {
    public ProductRepresentation(Product product, boolean withBrand) {
        this(product.getId(), product.getName(), withBrand ? product.getBrand().getName() : "Not loaded");
    }
}
