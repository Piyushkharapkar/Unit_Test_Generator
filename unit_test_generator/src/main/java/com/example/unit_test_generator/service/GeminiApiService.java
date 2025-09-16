package com.example.unit_test_generator.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class GeminiApiService {

    @Value("${gemini.api.url}")
    private String geminiUrl;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public String generateUnitTests(String fileContent, String language) {
        try {
            String prompt = String.format("Generate unit tests for the following %s code:\n\n%s", language, fileContent);

            ObjectNode root = JsonNodeFactory.instance.objectNode();
            ArrayNode contents = root.putArray("contents");
            ObjectNode part = contents.addObject().putArray("parts").addObject();
            part.put("text", prompt);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<String> entity = new HttpEntity<>(root.toString(), headers);

            JsonNode response = restTemplate.postForObject(geminiUrl, entity, JsonNode.class);

            return response.at("/candidates/0/content/parts/0/text").asText();

        } catch (Exception e) {
            return "Error generating tests: " + e.getMessage();
        }
    }
}
