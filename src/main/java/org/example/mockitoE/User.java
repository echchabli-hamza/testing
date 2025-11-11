package org.example.mockitoE;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;


@Service
public class User {
    private Long id;
    private String name;


    public User(String name) {
        this.id = 1L;
        this.name = name;

    }

    public Long getId() { return id; }
    public String getName() { return name; }
}
