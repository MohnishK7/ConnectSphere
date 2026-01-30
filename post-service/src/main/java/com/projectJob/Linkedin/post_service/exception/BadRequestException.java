/**
 * @author mohnishkumar on 29 Jan, 2026 at 14:17:30
 */

package com.projectJob.Linkedin.post_service.exception;

public class BadRequestException extends RuntimeException{
    public BadRequestException(String message) {
        super(message);
    }
}
