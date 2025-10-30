package com.example.ragchat.service;

import com.example.ragchat.model.ChatSession;
import com.example.ragchat.repository.ChatSessionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class SessionService {

    private final ChatSessionRepository repository;

    public SessionService(ChatSessionRepository repository) {
        this.repository = repository;
    }

    public ChatSession create(ChatSession s) {
        return repository.save(s);
    }

    public Optional<ChatSession> findById(UUID id) { return repository.findById(id); }

    public List<ChatSession> list() { return repository.findAll(); }

    @Transactional
    public void delete(UUID id) { repository.deleteById(id); }

    public ChatSession save(ChatSession s) { return repository.save(s); }
}
