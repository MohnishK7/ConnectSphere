/**
 * @author mohnishkumar on 29 Jan, 2026 at 17:05:09
 */

package com.projectJob.Linkedin.user_service.service;

import com.projectJob.Linkedin.user_service.dto.LoginRequestDto;
import com.projectJob.Linkedin.user_service.dto.SignupRequestDto;
import com.projectJob.Linkedin.user_service.dto.UserDto;
import com.projectJob.Linkedin.user_service.entity.User;
import com.projectJob.Linkedin.user_service.exception.BadRequestException;
import com.projectJob.Linkedin.user_service.exception.ResourceNotFoundException;
import com.projectJob.Linkedin.user_service.repository.UserRepository;
import com.projectJob.Linkedin.user_service.utils.PasswordUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final JwtService jwtService;

    public UserDto signUp(SignupRequestDto signupRequestDto) {

        boolean exists = userRepository.existsByEmail(signupRequestDto.getEmail());
        if(exists){
            throw new BadRequestException("User already exists, cannot signup again. ");
        }

        User user = modelMapper.map(signupRequestDto, User.class);
        user.setPassword(PasswordUtil.hashPassword(signupRequestDto.getPassword()));

        User savedUser = userRepository.save(user);
        return modelMapper.map(savedUser, UserDto.class);
    }

    public String login(LoginRequestDto loginRequestDto) {
        User user = userRepository.findByEmail(loginRequestDto.getEmail())
                .orElseThrow(()-> new ResourceNotFoundException("User not found with email: "+loginRequestDto.getEmail()));

        boolean isPasswordMatch = PasswordUtil.checkPassword(loginRequestDto.getPassword(),user.getPassword());
        if(!isPasswordMatch){
            throw new BadRequestException("Incorrect Password");
        }

        return jwtService.generateAccessToken(user);

    }
}
