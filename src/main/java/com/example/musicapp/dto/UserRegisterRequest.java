package com.example.musicapp.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

public class UserRegisterRequest {

    @NotBlank(message = "Username is required")
    private String username;

    @Size(min = 3, message = "Display name must be at least 3 characters long")
    private String displayName;

    @Email(message = "Invalid email format")
    private String email;

    public UserRegisterRequest() {}

    public UserRegisterRequest(String username, String displayName, String email) {
        this.username = username;
        this.displayName = displayName;
        this.email = email;
    }

    // getters and setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getDisplayName() { return displayName; }
    public void setDisplayName(String displayName) { this.displayName = displayName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
