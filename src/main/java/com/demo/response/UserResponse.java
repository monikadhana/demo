package com.demo.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponse {
    private Long userId;
    private String name;
    private int age;
    private String email;
}
