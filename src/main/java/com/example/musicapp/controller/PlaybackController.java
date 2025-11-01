
package com.example.musicapp.controller;

import com.example.musicapp.model.Song;
import com.example.musicapp.repository.SongRepository;
import com.example.musicapp.service.PlaybackService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/playback")
public class PlaybackController {
    private final PlaybackService svc;
    private final SongRepository songRepo;
    public PlaybackController(PlaybackService svc, SongRepository songRepo) {
        this.svc = svc;
        this.songRepo = songRepo;
    }

    @PostMapping("/play")
    public ResponseEntity<?> play(@RequestParam String username, @RequestParam Long songId) {
        Optional<Song> s = songRepo.findById(songId);
        if (!s.isPresent()) return ResponseEntity.badRequest().body("song not found");
        svc.play(username, s.get());
        return ResponseEntity.ok("playing");
    }

    @PostMapping("/pause")
    public ResponseEntity<?> pause(@RequestParam String username) {
        svc.pause(username);
        return ResponseEntity.ok("paused");
    }

    @PostMapping("/resume")
    public ResponseEntity<?> resume(@RequestParam String username) {
        svc.resume(username);
        return ResponseEntity.ok("resumed");
    }

    @PostMapping("/stop")
    public ResponseEntity<?> stop(@RequestParam String username) {
        svc.stop(username);
        return ResponseEntity.ok("stopped");
    }

    @GetMapping("/current")
    public ResponseEntity<?> current(@RequestParam String username) {
        Song s = svc.current(username);
        if (s == null) return ResponseEntity.ok("nothing playing");
        return ResponseEntity.ok(s);
    }
}
