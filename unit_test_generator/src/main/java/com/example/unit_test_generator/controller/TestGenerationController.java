package com.example.unit_test_generator.controller;

import com.example.unit_test_generator.dto.GitHubFile;
import com.example.unit_test_generator.dto.GitHubRepo;
import com.example.unit_test_generator.service.GitHubApiService;
import com.example.unit_test_generator.service.GeminiApiService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class TestGenerationController {

    private final GitHubApiService gitHubApiService;
    private final GeminiApiService geminiApiService;

    public TestGenerationController(GitHubApiService gitHubApiService, GeminiApiService geminiApiService) {
        this.gitHubApiService = gitHubApiService;
        this.geminiApiService = geminiApiService;
    }

    @GetMapping("/user/repos")
    public ResponseEntity<List<GitHubRepo>> getUserRepos(@AuthenticationPrincipal OAuth2User oauth2User) {
        String accessToken = getAccessToken(oauth2User);
        return gitHubApiService.getUserRepositories(accessToken);
    }

    @GetMapping("/repos/{owner}/{repo}/files")
    public ResponseEntity<List<GitHubFile>> getRepoContents(@AuthenticationPrincipal OAuth2User oauth2User,
                                                            @PathVariable String owner,
                                                            @PathVariable String repo,
                                                            @RequestParam(required = false, defaultValue = "") String path) {
        String accessToken = getAccessToken(oauth2User);
        return gitHubApiService.getRepoContents(accessToken, owner, repo, path);
    }

    @GetMapping("/repos/{owner}/{repo}/file-content")
    public String getFileContent(@AuthenticationPrincipal OAuth2User oauth2User,
                                 @PathVariable String owner,
                                 @PathVariable String repo,
                                 @RequestParam String path) {
        String accessToken = getAccessToken(oauth2User);
        return gitHubApiService.getFileContent(accessToken, owner, repo, path);
    }

    @PostMapping("/generate-tests")
    public String generateTests(@RequestBody String fileContent, @RequestParam String language) {
        return geminiApiService.generateUnitTests(fileContent, language);
    }

    private String getAccessToken(OAuth2User oauth2User) {
        // The principal's attributes should contain the access token
        Map<String, Object> attributes = oauth2User.getAttributes();

        Object accessToken = attributes.get("access_token");
        if (accessToken instanceof String) {
            return (String) accessToken;
        }

        throw new IllegalStateException("Failed to retrieve access token from authenticated user.");
    }
}