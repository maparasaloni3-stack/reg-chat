package com.example.ragchat.controller;

import com.example.ragchat.dto.AddMessageRequest;
import com.example.ragchat.model.ChatMessage;
import com.example.ragchat.model.ChatSession;
import com.example.ragchat.service.MessageService;
import com.example.ragchat.service.SessionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/sessions/{sessionId}/messages")
public class MessageController {

    private final MessageService messageService;
    private final SessionService sessionService;

    public MessageController(MessageService messageService, SessionService sessionService) {
        this.messageService = messageService;
        this.sessionService = sessionService;
    }

    @PostMapping
    public ResponseEntity<?> add(@PathVariable UUID sessionId, @RequestBody AddMessageRequest req) {
        var opt = sessionService.findById(sessionId);
        if (opt.isEmpty()) return ResponseEntity.notFound().build();
        ChatSession sess = opt.get();
        ChatMessage m = new ChatMessage();
        m.setSession(sess);
        m.setSender(req.getSender());
        m.setContent(req.getContent());
        m.setMetadata(req.getMetadata());
        ChatMessage saved = messageService.save(m);
        return ResponseEntity.status(201).body(saved);
    }

    @GetMapping
    public ResponseEntity<List<ChatMessage>> list(@PathVariable UUID sessionId) {
        var opt = sessionService.findById(sessionId);
        if (opt.isEmpty()) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(messageService.listForSession(opt.get()));
    }
}
