package com.idat.usersservice.controller;

import com.idat.usersservice.model.User;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/users")
public class UserController {

    private final List<User> users = new ArrayList<>();
    private final AtomicLong seq = new AtomicLong(1);

    @GetMapping
    public List<User> getAll() {
        return users;
    }

    @PostMapping
    public User create(@RequestBody User user) {
        user.setId(seq.getAndIncrement());
        users.add(user);
        return user;
    }
}