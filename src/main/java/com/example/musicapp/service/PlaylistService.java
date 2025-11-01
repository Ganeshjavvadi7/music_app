
package com.example.musicapp.service;

import com.example.musicapp.model.AppUser;
import com.example.musicapp.model.Playlist;
import com.example.musicapp.model.Song;
import com.example.musicapp.repository.PlaylistRepository;
import com.example.musicapp.repository.SongRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlaylistService {
    private final PlaylistRepository playlistRepo;
    private final SongRepository songRepo;

    public PlaylistService(PlaylistRepository playlistRepo, SongRepository songRepo) {
        this.playlistRepo = playlistRepo;
        this.songRepo = songRepo;
    }

    public Playlist createPlaylist(String name, AppUser owner) {
        Playlist p = new Playlist(name, owner);
        return playlistRepo.save(p);
    }

    public Optional<Playlist> addSong(Long playlistId, Long songId) {
        Optional<Playlist> p = playlistRepo.findById(playlistId);
        Optional<Song> s = songRepo.findById(songId);
        if (p.isPresent() && s.isPresent()) {
            p.get().getSongs().add(s.get());
            return Optional.of(playlistRepo.save(p.get()));
        }
        return Optional.empty();
    }

    public Optional<Playlist> removeSong(Long playlistId, Long songId) {
        Optional<Playlist> p = playlistRepo.findById(playlistId);
        if (p.isPresent()) {
            p.get().getSongs().removeIf(song -> song.getId().equals(songId));
            return Optional.of(playlistRepo.save(p.get()));
        }
        return Optional.empty();
    }

    public List<Playlist> getByOwner(AppUser owner) {
        return playlistRepo.findByOwner(owner);
    }
}
