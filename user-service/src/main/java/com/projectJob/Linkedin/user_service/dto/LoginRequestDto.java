/**
 * @author mohnishkumar on 29 Jan, 2026 at 15:51:11
 */

package com.projectJob.Linkedin.user_service.dto;

import lombok.Data;

@Data
public class LoginRequestDto {
    private String email;
    private String password;
}
