package com.example.api_version;

import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserDtoV1 userDtoV1(User user) {
        return new UserDtoV1(user.id(),
                user.name(),
                user.email());
    }

    public UserDtoV2 userDtoV2(User user) {
        return new UserDtoV2(user.id(),
                user.name().split("\\s")[0],
                user.name().split("\\s")[1],
                user.email());
    }
}
