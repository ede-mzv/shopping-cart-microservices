package com.shoppingcart.products.service;

import com.shoppingcart.products.dto.ProductResponse;

import java.util.List;

/**
 * Service contract for managing product information retrieved
 * from the external FakeStoreAPI.
 */
public interface ProductService {

    /**
     * Retrieves all available products.
     *
     * @return a list of all products
     */
    List<ProductResponse> getAllProducts();

    /**
     * Retrieves a single product by its identifier.
     *
     * @param id the product identifier
     * @return the product matching the given id
     */
    ProductResponse getProductById(Long id);

    /**
     * Retrieves all products belonging to a specific category.
     *
     * @param category the category name
     * @return a list of products in the given category
     */
    List<ProductResponse> getProductsByCategory(String category);

    /**
     * Retrieves all available product categories.
     *
     * @return a list of category names
     */
    List<String> getAllCategories();
}