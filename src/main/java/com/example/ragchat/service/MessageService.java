package com.example.ragchat.service;

import com.example.ragchat.model.ChatMessage;
import com.example.ragchat.model.ChatSession;
import com.example.ragchat.repository.ChatMessageRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageService {

    private final ChatMessageRepository repo;

    public MessageService(ChatMessageRepository repo) { this.repo = repo; }

    public ChatMessage save(ChatMessage m) { return repo.save(m); }

    public List<ChatMessage> listForSession(ChatSession s) { return repo.findBySessionOrderByCreatedAtAsc(s); }
}
