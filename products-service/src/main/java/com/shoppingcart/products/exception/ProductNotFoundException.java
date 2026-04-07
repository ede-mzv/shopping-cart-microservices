package com.shoppingcart.products.exception;

/**
 * Exception thrown when a product cannot be found in the external API.
 */
public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(String message) {
        super(message);
    }
}