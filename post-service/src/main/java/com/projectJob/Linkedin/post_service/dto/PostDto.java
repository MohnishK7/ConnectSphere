/**
 * @author mohnishkumar on 29 Jan, 2026 at 13:34:57
 */

package com.projectJob.Linkedin.post_service.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PostDto {
    private Long id;
    private String content;
    private Long userId;
    private LocalDateTime createdAt;
}
