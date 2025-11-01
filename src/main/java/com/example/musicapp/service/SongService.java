
package com.example.musicapp.service;

import com.example.musicapp.model.Song;
import com.example.musicapp.repository.SongRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SongService {
    private final SongRepository repo;

    public SongService(SongRepository repo) { this.repo = repo; }

    public Song addSong(Song s) { return repo.save(s); }
    public List<Song> listAll() { return repo.findAll(); }
    public List<Song> searchByTitle(String q) { return repo.findByTitleContainingIgnoreCase(q); }
    public List<Song> searchByArtist(String q) { return repo.findByArtistContainingIgnoreCase(q); }
    public List<Song> searchByGenre(String q) { return repo.findByGenreContainingIgnoreCase(q); }
}
