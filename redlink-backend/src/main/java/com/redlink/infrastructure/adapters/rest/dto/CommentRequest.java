package com.redlink.infrastructure.adapters.rest.dto;

public record CommentRequest(String userId, String parentCommentId, String content) {}
