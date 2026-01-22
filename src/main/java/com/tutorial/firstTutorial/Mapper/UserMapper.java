package com.tutorial.firstTutorial.Mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.tutorial.firstTutorial.Domain.User;
import com.tutorial.firstTutorial.Model.UserRequestDto;
import com.tutorial.firstTutorial.Model.UserResponseDto;

@Mapper(componentModel = "spring",nullValuePropertyMappingStrategy  = NullValuePropertyMappingStrategy.IGNORE)
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    public User toEntity (UserRequestDto userRequest);

    public UserResponseDto toResponseDto(User user);

    public List<UserResponseDto> toResponseDtos(List<User> users);
}
