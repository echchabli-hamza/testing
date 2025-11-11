package org.example.mockitoE;


import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserRepository {
    public Optional<User> findById(Long id) {

        return Optional.of(new User( "Hamza"));
    }
}