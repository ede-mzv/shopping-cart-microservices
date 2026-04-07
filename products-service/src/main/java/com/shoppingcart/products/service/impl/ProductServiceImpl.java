package com.shoppingcart.products.service.impl;

import com.shoppingcart.products.dto.ProductResponse;
import com.shoppingcart.products.exception.ProductNotFoundException;
import com.shoppingcart.products.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

/**
 * Default implementation of {@link ProductService} that acts as a proxy
 * to the external FakeStoreAPI using Spring's RestClient.
 */
@Service
public class ProductServiceImpl implements ProductService {

    private static final Logger log = LoggerFactory.getLogger(ProductServiceImpl.class);

    private final RestClient fakeStoreRestClient;

    public ProductServiceImpl(RestClient fakeStoreRestClient) {
        this.fakeStoreRestClient = fakeStoreRestClient;
    }

    @Override
    public List<ProductResponse> getAllProducts() {
        log.info("Fetching all products from FakeStoreAPI");
        return fakeStoreRestClient.get()
                .uri("/products")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {
                });
    }

    @Override
    public ProductResponse getProductById(Long id) {
        log.info("Fetching product with id: {}", id);
        ProductResponse product = fakeStoreRestClient.get()
                .uri("/products/{id}", id)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError,
                        (request, response) -> {
                            throw new ProductNotFoundException(
                                    "Product not found with id: " + id);
                        })
                .body(ProductResponse.class);

        if (product == null || product.id() == null) {
            throw new ProductNotFoundException("Product not found with id: " + id);
        }

        return product;
    }

    @Override
    public List<ProductResponse> getProductsByCategory(String category) {
        log.info("Fetching products for category: {}", category);
        return fakeStoreRestClient.get()
                .uri("/products/category/{category}", category)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {
                });
    }

    @Override
    public List<String> getAllCategories() {
        log.info("Fetching all product categories from FakeStoreAPI");
        return fakeStoreRestClient.get()
                .uri("/products/categories")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {
                });
    }
}