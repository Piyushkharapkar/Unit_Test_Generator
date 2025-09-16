package com.example.unit_test_generator.dto;

public class GitHubFile {
    private String name;
    private String type;
    private String path;
    private String content; // Base64 encoded file content
    private String download_url;

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public String getDownload_url() { return download_url; }
    public void setDownload_url(String download_url) { this.download_url = download_url; }
}
