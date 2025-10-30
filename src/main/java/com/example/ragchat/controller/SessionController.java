package com.example.ragchat.controller;

import com.example.ragchat.dto.CreateSessionRequest;
import com.example.ragchat.model.ChatSession;
import com.example.ragchat.service.SessionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/sessions")
public class SessionController {

    private final SessionService service;

    public SessionController(SessionService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<ChatSession> create(@RequestBody CreateSessionRequest req) {
        ChatSession s = new ChatSession();
        if (req.getUserId() != null) {
            try { s.setUserId(UUID.fromString(req.getUserId())); } catch (Exception ignored) {}
        }
        s.setTitle(req.getTitle());
        ChatSession saved = service.create(s);
        return ResponseEntity.status(201).body(saved);
    }

    @GetMapping
    public List<ChatSession> list() { return service.list(); }

    @PatchMapping("/{id}")
    public ResponseEntity<ChatSession> rename(@PathVariable UUID id, @RequestBody CreateSessionRequest req) {
        return service.findById(id).map(s -> {
            s.setTitle(req.getTitle());
            return ResponseEntity.ok(service.save(s));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/favorite")
    public ResponseEntity<ChatSession> toggleFavorite(@PathVariable UUID id) {
        return service.findById(id).map(s -> {
            s.setFavorite(!s.isFavorite());
            return ResponseEntity.ok(service.save(s));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
