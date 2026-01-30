/**
 * @author mohnishkumar on 29 Jan, 2026 at 14:34:38
 */

package com.projectJob.Linkedin.post_service.service;

import com.projectJob.Linkedin.post_service.entity.PostLike;
import com.projectJob.Linkedin.post_service.exception.BadRequestException;
import com.projectJob.Linkedin.post_service.exception.ResourceNotFoundException;
import com.projectJob.Linkedin.post_service.repository.PostLikeRepository;
import com.projectJob.Linkedin.post_service.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PostLikeService {
    private final PostLikeRepository postLikeRepository;
    private final PostRepository postRepository;

    public void likePost(Long postId, Long userId){
        log.info("Attempting to like the post with id {}", postId);
        boolean exists = postRepository.existsById(postId);
        if(!exists) throw new ResourceNotFoundException("Post not found with id: "+postId);

        boolean alreadyLiked = postLikeRepository.existsByUserIdAndPostId(userId, postId);
        if(alreadyLiked) throw new BadRequestException("Cannot liked same post again. ");

        PostLike postLike = new PostLike();
        postLike.setPostId(postId);
        postLike.setUserId(userId);
        postLikeRepository.save(postLike);
        log.info("Post with id : {} liked successfully", postId);


    }

    public void unlikedPost(Long postId, long userId) {
        log.info("Attempting to unlike the post with id {}", postId);
        boolean exists = postRepository.existsById(postId);
        if(!exists) throw new ResourceNotFoundException("Post not found with id: "+postId);

        boolean alreadyLiked = postLikeRepository.existsByUserIdAndPostId(userId, postId);
        if(!alreadyLiked) throw new BadRequestException("Cannot unliked same post which is not liked. ");

        postLikeRepository.deleteByUserIdAndPostId(userId, postId);
        log.info("Post with id : {} unliked successfully", postId);

    }
}
