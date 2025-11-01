package com.example.musicapp.controller;

import com.example.musicapp.model.AppUser;
import com.example.musicapp.model.Playlist;
import com.example.musicapp.service.PlaylistService;
import com.example.musicapp.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/playlists")
public class PlaylistController {

    private final PlaylistService playlistService;
    private final UserService userService;

    public PlaylistController(PlaylistService playlistService, UserService userService) {
        this.playlistService = playlistService;
        this.userService = userService;
    }

    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestParam String username, @RequestParam String name) {
        System.out.println("Playlist Controller");
        Optional<AppUser> u = userService.findByUsername(username);
        if (!u.isPresent()) {
            return ResponseEntity.badRequest().body("user not found");
        }
        System.out.println("Playlist Controller...");
        Playlist p = playlistService.createPlaylist(name, u.get());
        return ResponseEntity.ok(p);
    }

    @PostMapping("/{playlistId}/add")
    public ResponseEntity<?> addSong(@PathVariable Long playlistId, @RequestParam Long songId) {
        return playlistService.addSong(playlistId, songId)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.badRequest().body("playlist or song not found"));
    }

    @PostMapping("/{playlistId}/remove")
    public ResponseEntity<?> removeSong(@PathVariable Long playlistId, @RequestParam Long songId) {
        return playlistService.removeSong(playlistId, songId)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.badRequest().body("playlist not found"));
    }

    @GetMapping("/by-user")
    public ResponseEntity<?> byUser(@RequestParam String username) {
        return userService.findByUsername(username)
                .<ResponseEntity<?>>map(u -> ResponseEntity.ok(playlistService.getByOwner(u)))
                .orElse(ResponseEntity.badRequest().body("user not found"));
    }
}
