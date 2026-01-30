/**
 * @author mohnishkumar on 29 Jan, 2026 at 13:38:19
 */

package com.projectJob.Linkedin.post_service.repository;

import com.projectJob.Linkedin.post_service.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {
    List<Post> findByUserId(Long userId);
}
