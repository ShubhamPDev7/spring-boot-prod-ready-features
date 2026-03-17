package com.codingshuttle.shubham.prodreadyfeatures.prodreadyfeatures.controllers;

import com.codingshuttle.shubham.prodreadyfeatures.prodreadyfeatures.dto.PostDto;
import com.codingshuttle.shubham.prodreadyfeatures.prodreadyfeatures.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/posts")
public class PostController {

    private final PostService postService;

    @GetMapping
    public List<PostDto> getAllPosts() {
        return postService.getAllPosts();
    }

    @GetMapping("/{postId}")
    public PostDto getPostById(@PathVariable Long postId) {
        return postService.getPostById(postId);
    }

    @PostMapping
    public PostDto createNewPost(@RequestBody PostDto inputPost) {
        return postService.createNewPost(inputPost);
    }

    @PutMapping("/{postId}")
    public PostDto updatePost(@PathVariable Long postId, @RequestBody PostDto inputPost) {
        return postService.updatePost(inputPost, postId);
    }
}
