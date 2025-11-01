
package com.example.musicapp.repository;

import com.example.musicapp.model.Playlist;
import com.example.musicapp.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PlaylistRepository extends JpaRepository<Playlist, Long> {
    List<Playlist> findByOwner(AppUser owner);
}
