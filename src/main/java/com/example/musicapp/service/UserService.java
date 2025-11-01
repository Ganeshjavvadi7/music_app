
package com.example.musicapp.service;

import com.example.musicapp.model.AppUser;
import com.example.musicapp.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    private final UserRepository repo;
    public UserService(UserRepository repo) { this.repo = repo; }

    public AppUser register(AppUser u) {
        return repo.save(u);
    }

    public Optional<AppUser> findByUsername(String username) {
        return repo.findByUsername(username);
    }
}
