/**
 * @author mohnishkumar on 29 Jan, 2026 at 14:32:38
 */

package com.projectJob.Linkedin.post_service.controller;

import com.projectJob.Linkedin.post_service.service.PostLikeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/likes")
@RequiredArgsConstructor

public class LikesController {
    private final PostLikeService postLikeService;
    @PostMapping("/{postId}")
    public ResponseEntity<Void> likedPost(@PathVariable Long postId){
        postLikeService.likePost(postId, 1L);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{postId}")
    public ResponseEntity<Void> unLikedPost(@PathVariable Long postId){
        postLikeService.unlikedPost(postId, 1L);
        return ResponseEntity.noContent().build();
    }
}
