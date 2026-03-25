package com.qa.rt.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

/**
 * Base REST Client - Abstraction for RestTemplate operations
 * Provides low-level HTTP operations
 */
public class BaseRestClient {

    protected static final Logger logger = LoggerFactory.getLogger(BaseRestClient.class);

    protected RestTemplate restTemplate;
    protected HttpHeaders headers;
    protected static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public BaseRestClient() {
        this.restTemplate = new RestTemplate();
        this.headers = new HttpHeaders();
        this.headers.set("Content-Type", "application/json");
        this.headers.set("Accept", "application/json");
    }

    /**
     * GET request
     */
    protected ResponseEntity<String> get(String url) {
        logger.info("GET: {}", url);
        try {
            ResponseEntity<String> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    new HttpEntity<>(headers),
                    String.class
            );
            logger.debug("Response: {}", response.getBody());
            return response;
        } catch (HttpClientErrorException e) {
            logger.warn("GET error: {}", e.getMessage());
            return ResponseEntity.status(e.getStatusCode()).body(e.getResponseBodyAsString());
        }
    }

    /**
     * POST request
     */
    protected ResponseEntity<String> post(String url, JsonObject payload) {
        String body = gson.toJson(payload);
        logger.info("POST: {}", url);
        logger.debug("Payload: {}", body);
        try {
            ResponseEntity<String> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    new HttpEntity<>(body, headers),
                    String.class
            );
            logger.debug("Response: {}", response.getBody());
            return response;
        } catch (HttpClientErrorException e) {
            logger.warn("POST error: {}", e.getMessage());
            return ResponseEntity.status(e.getStatusCode()).body(e.getResponseBodyAsString());
        }
    }

    /**
     * PUT request
     */
    protected ResponseEntity<String> put(String url, JsonObject payload) {
        String body = gson.toJson(payload);
        logger.info("PUT: {}", url);
        logger.debug("Payload: {}", body);
        try {
            ResponseEntity<String> response = restTemplate.exchange(
                    url,
                    HttpMethod.PUT,
                    new HttpEntity<>(body, headers),
                    String.class
            );
            logger.debug("Response: {}", response.getBody());
            return response;
        } catch (HttpClientErrorException e) {
            logger.warn("PUT error: {}", e.getMessage());
            return ResponseEntity.status(e.getStatusCode()).body(e.getResponseBodyAsString());
        }
    }

    /**
     * PATCH request
     */
    protected ResponseEntity<String> patch(String url, JsonObject payload) {
        String body = gson.toJson(payload);
        logger.info("PATCH: {}", url);
        logger.debug("Payload: {}", body);
        try {
            ResponseEntity<String> response = restTemplate.exchange(
                    url,
                    HttpMethod.PATCH,
                    new HttpEntity<>(body, headers),
                    String.class
            );
            logger.debug("Response: {}", response.getBody());
            return response;
        } catch (HttpClientErrorException e) {
            logger.warn("PATCH error: {}", e.getMessage());
            return ResponseEntity.status(e.getStatusCode()).body(e.getResponseBodyAsString());
        }
    }

    /**
     * DELETE request
     */
    protected ResponseEntity<String> delete(String url) {
        logger.info("DELETE: {}", url);
        try {
            ResponseEntity<String> response = restTemplate.exchange(
                    url,
                    HttpMethod.DELETE,
                    new HttpEntity<>(headers),
                    String.class
            );
            logger.debug("Response: {}", response.getBody());
            return response;
        } catch (HttpClientErrorException e) {
            logger.warn("DELETE error: {}", e.getMessage());
            return ResponseEntity.status(e.getStatusCode()).body(e.getResponseBodyAsString());
        }
    }
}
