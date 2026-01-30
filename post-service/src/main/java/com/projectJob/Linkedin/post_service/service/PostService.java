/**
 * @author mohnishkumar on 29 Jan, 2026 at 13:39:14
 */

package com.projectJob.Linkedin.post_service.service;

import com.projectJob.Linkedin.post_service.dto.PostCreateRequestDto;
import com.projectJob.Linkedin.post_service.dto.PostDto;
import com.projectJob.Linkedin.post_service.entity.Post;
import com.projectJob.Linkedin.post_service.exception.ResourceNotFoundException;
import com.projectJob.Linkedin.post_service.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class PostService {
    private final PostRepository postRepository;
    private final ModelMapper modelMapper;

    public PostDto createPost(PostCreateRequestDto postDto, Long userId) {
        Post post = modelMapper.map(postDto, Post.class);
        post.setUserId(userId);

        Post savedPost = postRepository.save(post);
        return modelMapper.map(savedPost, PostDto.class);
    }

    public PostDto getPostById(Long postId) {
        log.debug("Retrieving post with id {} ", postId);
        Post post =  postRepository.findById(postId).orElseThrow(()->
                new ResourceNotFoundException("Post with id not found: "+postId));
        return modelMapper.map(post, PostDto.class);
    }

    public List<PostDto> getAllPostOfUser(Long userId) {
        List<Post> posts = postRepository.findByUserId(userId);
       return posts
                .stream()
                .map((element)-> modelMapper.map(element, PostDto.class))
                .collect(Collectors.toList());
    }
}
