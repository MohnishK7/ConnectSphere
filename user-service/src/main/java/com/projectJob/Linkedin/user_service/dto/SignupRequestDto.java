/**
 * @author mohnishkumar on 29 Jan, 2026 at 15:52:04
 */

package com.projectJob.Linkedin.user_service.dto;

import lombok.Data;

@Data
public class SignupRequestDto {
    private String name;
    private String email;
    private String password;
}
