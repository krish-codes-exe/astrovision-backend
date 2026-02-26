package com.example.nasa.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class NasaService {

    private final RestTemplate restTemplate;

    @Value("${nasa.api.key}")
    private String apiKey;

    @Value("${nasa.api.url}")
    private String apiUrl;

    public NasaService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String getApodData() {
        String url = apiUrl + "?api_key=" + apiKey;
        return restTemplate.getForObject(url, String.class);
    }
}