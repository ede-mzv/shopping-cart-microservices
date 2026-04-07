package com.shoppingcart.products.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

/**
 * Configuration class that defines the RestClient bean used to
 * communicate with the external FakeStoreAPI.
 */
@Configuration
public class RestClientConfig {

    private final String fakeStoreBaseUrl;

    public RestClientConfig(@Value("${fakestore.api.base-url}") String fakeStoreBaseUrl) {
        this.fakeStoreBaseUrl = fakeStoreBaseUrl;
    }

    /**
     * Creates a RestClient instance pre-configured with the FakeStoreAPI base URL.
     *
     * @return a configured RestClient ready to perform HTTP calls
     */
    @Bean
    public RestClient fakeStoreRestClient() {
        return RestClient.builder()
                .baseUrl(fakeStoreBaseUrl)
                .build();
    }
}