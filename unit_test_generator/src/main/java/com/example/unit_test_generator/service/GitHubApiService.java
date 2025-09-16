package com.example.unit_test_generator.service;

import com.example.unit_test_generator.dto.GitHubFile;
import com.example.unit_test_generator.dto.GitHubRepo;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.net.URI;
import java.util.List;
import java.util.Base64;

@Service
public class GitHubApiService {

    private final RestTemplate restTemplate = new RestTemplate();

    public ResponseEntity<List<GitHubRepo>> getUserRepositories(String accessToken) {
        String url = "https://api.github.com/user/repos";
        HttpHeaders headers = createAuthHeaders(accessToken);
        RequestEntity<Void> request = new RequestEntity<>(headers, HttpMethod.GET, URI.create(url));
        return restTemplate.exchange(request, new ParameterizedTypeReference<List<GitHubRepo>>() {});
    }

    public ResponseEntity<List<GitHubFile>> getRepoContents(String accessToken, String owner, String repo, String path) {
        String url = String.format("https://api.github.com/repos/%s/%s/contents/%s", owner, repo, path);
        HttpHeaders headers = createAuthHeaders(accessToken);
        RequestEntity<Void> request = new RequestEntity<>(headers, HttpMethod.GET, URI.create(url));
        return restTemplate.exchange(request, new ParameterizedTypeReference<List<GitHubFile>>() {});
    }

    public String getFileContent(String accessToken, String owner, String repo, String filePath) {
        String url = String.format("https://api.github.com/repos/%s/%s/contents/%s", owner, repo, filePath);
        HttpHeaders headers = createAuthHeaders(accessToken);
        RequestEntity<Void> request = new RequestEntity<>(headers, HttpMethod.GET, URI.create(url));
        ResponseEntity<GitHubFile> response = restTemplate.exchange(request, GitHubFile.class);

        GitHubFile file = response.getBody();
        if (file != null && "file".equals(file.getType()) && file.getContent() != null) {
            return new String(Base64.getDecoder().decode(file.getContent()));
        }
        return "";
    }

    private HttpHeaders createAuthHeaders(String accessToken) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + accessToken);
        return headers;
    }
}