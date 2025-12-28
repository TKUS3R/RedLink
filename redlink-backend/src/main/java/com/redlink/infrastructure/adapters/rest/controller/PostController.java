package com.redlink.infrastructure.adapters.rest.controller;

import com.redlink.application.ports.in.InteractionUseCase;
import com.redlink.application.ports.in.PostUseCase;
import com.redlink.infrastructure.adapters.rest.dto.CommentRequest;
import com.redlink.infrastructure.adapters.rest.dto.CreatePostRequest;
import com.redlink.infrastructure.adapters.rest.dto.LikeRequest;
import com.redlink.model.post.Post;
import com.redlink.model.post.PostVisibility;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostUseCase posts;
    private final InteractionUseCase interaction;

    public PostController(PostUseCase posts, InteractionUseCase interaction) {
        this.posts = posts;
        this.interaction = interaction;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody CreatePostRequest req) {
        UUID authorId = UUID.fromString(req.authorId());
        PostVisibility visibility = req.visibility() == null ? PostVisibility.PUBLIC : PostVisibility.valueOf(req.visibility());
        UUID postId = posts.createPost(authorId, req.content(), visibility);
        return ResponseEntity.ok(Map.of("postId", postId.toString()));
    }

    @GetMapping
    public List<Post> latest(@RequestParam(defaultValue = "20") int limit) {
        return posts.latest(limit);
    }

    @PostMapping("/{postId}/likes")
    public ResponseEntity<?> like(@PathVariable String postId, @RequestBody LikeRequest req) {
        interaction.like(UUID.fromString(req.userId()), UUID.fromString(postId));
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{postId}/likes/{userId}")
    public ResponseEntity<?> unlike(@PathVariable String postId, @PathVariable String userId) {
        interaction.unlike(UUID.fromString(userId), UUID.fromString(postId));
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{postId}/comments")
    public ResponseEntity<?> comment(@PathVariable String postId, @RequestBody CommentRequest req) {
        UUID parent = (req.parentCommentId() == null || req.parentCommentId().isBlank())
                ? null
                : UUID.fromString(req.parentCommentId());

        UUID id = interaction.comment(UUID.fromString(postId), UUID.fromString(req.userId()), parent, req.content());
        return ResponseEntity.ok(Map.of("commentId", id.toString()));
    }
}
