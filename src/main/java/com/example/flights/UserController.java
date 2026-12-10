package com.example.flights;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    public record User(long id, String name) {}

    private static final List<User> users = List.of(
            new User(1L, "Alla"),
            new User(2L, "Anna")
    );

    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable long id) {
        return users.stream()
                .filter(user -> user.id() == id)
                .findFirst()
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}