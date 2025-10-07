package com.example.mini_reddit_test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class PostService {
    private final Map<Long, Post> posts = new HashMap<>();
    private Long postIdCounter = 1L;
    private Long commentIdCounter = 1L;

   
    public List<Post> getAllPosts() {
        return new ArrayList<>(posts.values());
    }

    public Post getPostById(Long id) {
        return posts.get(id);
    }

    public Post createPost(Post post) {
        post.setId(postIdCounter++);
        posts.put(post.getId(), post);
        return post;
    }

    public Post updatePost(Long id, Post updatedPost) {
        Post post = posts.get(id);
        if (post != null) {
            post.setTitle(updatedPost.getTitle());
            post.setContent(updatedPost.getContent());
        }
        return post;
    }

    public void deletePost(Long id) {
        posts.remove(id);
    }

    public Comment addComment(Long postId, Comment comment) {
        Post post = posts.get(postId);
        if (post != null) {
            comment.setId(commentIdCounter++);
            post.getComments().add(comment);
            return comment;
        }
        return null;
    }

    public boolean deleteComment(Long postId, Long commentId) {

    	Post post = posts.get(postId);
        if (post != null) {
            return post.getComments().removeIf(c -> c.getId().equals(commentId));
        }
        return false;
    }
}
