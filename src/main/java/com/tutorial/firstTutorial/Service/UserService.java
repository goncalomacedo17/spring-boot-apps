package com.tutorial.firstTutorial.Service;

import java.util.*;

import org.springframework.stereotype.Service;

import com.tutorial.firstTutorial.Mapper.UserMapper;
import com.tutorial.firstTutorial.Model.UserRequestDto;
import com.tutorial.firstTutorial.Model.UserResponseDto;
import com.tutorial.firstTutorial.Repository.UserRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserResponseDto createUser(UserRequestDto userRequest){
        return userMapper.toResponseDto(userRepository.save(userMapper.toEntity(userRequest)));
    }

    public List<UserResponseDto> getUsers(){
        return userMapper.toResponseDtos(userRepository.findAll());
        
    }
}
