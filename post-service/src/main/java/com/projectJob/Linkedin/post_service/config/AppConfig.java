/**
 * @author mohnishkumar on 29 Jan, 2026 at 13:18:40
 */

package com.projectJob.Linkedin.post_service.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public ModelMapper modelMapper(){
        return new ModelMapper();
    }
}
