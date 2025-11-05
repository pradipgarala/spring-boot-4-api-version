package com.example.api_version;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class UserRepository {

    private final List<User> userList = new ArrayList<>();

    public List<User> findAll() {
        return userList;
    }

    public Optional<User> findById(Integer id) {
        return userList.stream()
                .filter(u -> u.id().equals(id))
                .findFirst();
    }

    @PostConstruct
    public void init() {
        userList.add(new User(1, "alice primary", "alice@example.com"));
    }
}
