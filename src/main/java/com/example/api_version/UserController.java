package com.example.api_version;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserController(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @GetMapping(value = "/{version}/users", version = "1.0.0")
    public List<UserDtoV1> findAll() {
        return userRepository.findAll().stream()
                .map(userMapper::userDtoV1)
                .toList();
    }

    @GetMapping(value = "/{version}/users", version = "1.1.0")
    public List<UserDtoV1> findAll1_1() {
        return userRepository.findAll().stream()
                .map(userMapper::userDtoV1)
                .toList();
    }

    @GetMapping(value = "/{version}/users", version = "2.0.0")
    public List<UserDtoV2> findAllV2() {
        return userRepository.findAll().stream()
                .map(userMapper::userDtoV2)
                .toList();
    }
}
