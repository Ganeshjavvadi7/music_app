
package com.example.musicapp.service;

import com.example.musicapp.model.Song;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class PlaybackService {
    // per-username playback state
    private static class State {
        Song current;
        boolean playing;
        int positionSeconds;
    }

    private final Map<String, State> states = new ConcurrentHashMap<>();

    public void play(String username, Song song) {
        State s = new State();
        s.current = song;
        s.playing = true;
        s.positionSeconds = 0;
        states.put(username, s);
    }

    public void pause(String username) {
        State s = states.get(username);
        if (s != null) s.playing = false;
    }

    public void resume(String username) {
        State s = states.get(username);
        if (s != null) s.playing = true;
    }

    public void stop(String username) {
        states.remove(username);
    }

    public Song current(String username) {
        State s = states.get(username);
        return s == null ? null : s.current;
    }
}
