package com.redlink.application.ports.in;

import com.redlink.model.post.Post;
import com.redlink.model.post.PostVisibility;

import java.util.List;
import java.util.UUID;

public interface PostUseCase {
    UUID createPost(UUID authorId, String content, PostVisibility visibility);
    List<Post> latest(int limit);
}
