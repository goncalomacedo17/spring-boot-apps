package com.tutorial.firstTutorial.Model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponseDto {
    private String name;
    private String email;
}
