package com.codingshuttle.shubham.prodreadyfeatures.prodreadyfeatures.service;

import com.codingshuttle.shubham.prodreadyfeatures.prodreadyfeatures.dto.PostDto;
import org.springframework.stereotype.Service;

import java.util.List;

public interface PostService{

    List<PostDto> getAllPosts();
    PostDto createNewPost(PostDto inputPost);

    PostDto getPostById(Long postId);

    PostDto updatePost(PostDto inputPost, Long postId);
}
