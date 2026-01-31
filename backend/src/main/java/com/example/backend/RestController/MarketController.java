package com.example.backend.RestController;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@RestController
public class MarketController {

    private final RestTemplate restTemplate;

    public MarketController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping("/api/equities")
    public List<Map<String, Object>> getEquities() {
        String flaskApiUrl = "http://localhost:5000/api/stocks";
        List<Map<String, Object>> stocks = restTemplate.getForObject(flaskApiUrl, List.class);
        return stocks;
    }
}
