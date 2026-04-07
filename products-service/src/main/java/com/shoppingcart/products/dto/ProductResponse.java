package com.shoppingcart.products.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Represents a product retrieved from the external FakeStoreAPI.
 * Uses a Java record for immutability and conciseness.
 */

public record ProductResponse(
        Long id,
        String title,
        Double price,
        String description,
        String category,
        String image,
        @JsonProperty("rating") Rating rating) {

    /**
     * Nested record representing the rating information of a product.
     */
    public record Rating(
            Double rate,
            Integer count) {
    }
}