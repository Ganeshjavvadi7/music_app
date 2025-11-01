
package com.example.musicapp.controller;

import com.example.musicapp.model.Song;
import com.example.musicapp.service.SongService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/songs")
public class SongController {
    private final SongService svc;
    public SongController(SongService svc) { this.svc = svc; }

    @GetMapping
    public List<Song> list() { return svc.listAll(); }

    @GetMapping("/search")
    public List<Song> search(@RequestParam(value="title", required=false) String title,
                             @RequestParam(value="artist", required=false) String artist,
                             @RequestParam(value="genre", required=false) String genre) {
        if (title != null) return svc.searchByTitle(title);
        if (artist != null) return svc.searchByArtist(artist);
        if (genre != null) return svc.searchByGenre(genre);
        return svc.listAll();
    }

    @PostMapping("/add")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> add(@RequestBody Song s) {
        return ResponseEntity.ok(svc.addSong(s));
    }
}
