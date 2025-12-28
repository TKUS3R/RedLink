package com.redlink.infrastructure.adapters.rest.dto;

public record CreatePostRequest(String authorId, String content, String visibility) {}
