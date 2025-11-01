
package com.example.musicapp.config;

import com.example.musicapp.model.AppUser;
import com.example.musicapp.model.Song;
import com.example.musicapp.repository.SongRepository;
import com.example.musicapp.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.Optional;

@Configuration
public class DataInitializer {
    @Bean
    public CommandLineRunner init(UserRepository userRepo, SongRepository songRepo) {
        return args -> {
            if (!userRepo.findByUsername("user").isPresent()) {
                userRepo.save(new AppUser("user", "Demo User", "user@example.com"));
            }
            if (!userRepo.findByUsername("admin").isPresent()) {
                userRepo.save(new AppUser("admin", "Admin", "admin@example.com"));
            }

            if (songRepo.count() == 0) {
                songRepo.save(new Song("Shape of You", "Ed Sheeran", "Pop", 233));
                songRepo.save(new Song("Blinding Lights", "The Weeknd", "Pop", 200));
                songRepo.save(new Song("Bohemian Rhapsody", "Queen", "Rock", 354));
            }
        };
    }
}
