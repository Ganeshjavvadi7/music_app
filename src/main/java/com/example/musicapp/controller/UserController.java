
package com.example.musicapp.controller;

import com.example.musicapp.dto.UserRegisterRequest;
import com.example.musicapp.model.AppUser;
import com.example.musicapp.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService svc;
    public UserController(UserService svc) { this.svc = svc; }
    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody UserRegisterRequest request) {
        AppUser user = new AppUser(request.getUsername(), request.getDisplayName(), request.getEmail());
        return ResponseEntity.ok(svc.register(user));
    }

    @GetMapping("/me")
    public ResponseEntity<?> me(@RequestParam("username") String username) {
        return svc.findByUsername(username)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
