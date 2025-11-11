package org.example.mockitoE;


import java.util.Optional;

public class UserRepository {
    public Optional<User> findById(Long id) {

        return Optional.of(new User(id, "Hamza"));
    }
}