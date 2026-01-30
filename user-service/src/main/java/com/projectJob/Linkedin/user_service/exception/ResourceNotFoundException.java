/**
 * @author mohnishkumar on 29 Jan, 2026 at 14:16:20
 */

package com.projectJob.Linkedin.user_service.exception;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
