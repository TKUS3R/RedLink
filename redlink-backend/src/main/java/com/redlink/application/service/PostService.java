package com.redlink.application.service;

import com.redlink.application.ports.in.PostUseCase;
import com.redlink.application.ports.out.PostRepositoryPort;
import com.redlink.application.ports.out.UserRepositoryPort;
import com.redlink.model.post.Post;
import com.redlink.model.post.PostVisibility;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class PostService implements PostUseCase {

    private final PostRepositoryPort postRepository;
    private final UserRepositoryPort userRepository;

    public PostService(PostRepositoryPort postRepository, UserRepositoryPort userRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    @Override
    public UUID createPost(UUID authorId, String content, PostVisibility visibility) {
        userRepository.findById(authorId).orElseThrow(() -> new IllegalArgumentException("Author not found"));
        Post post = Post.create(authorId, content, visibility);
        return postRepository.save(post).getId();
    }

    @Override
    public List<Post> latest(int limit) {
        int safeLimit = Math.max(1, Math.min(limit, 100));
        return postRepository.findLatest(safeLimit);
    }
}
