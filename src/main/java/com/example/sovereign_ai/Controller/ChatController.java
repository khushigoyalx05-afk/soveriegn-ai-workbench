
package com.example.sovereign_ai.Controller;

import com.example.sovereign_ai.Service.ChatService;
import com.example.sovereign_ai.entity.ChatMessage;
import com.example.sovereign_ai.entity.Conversation;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }


    @PostMapping("/conversations")
    public Conversation createConversation(
            @RequestParam(defaultValue = "New Chat") String title) {

        return chatService.createConversation(title);
    }


    @PostMapping(
            value = "/conversations/{conversationId}/chat",
            produces = "text/plain"
    )
    public Flux<String> chat(
            @PathVariable Long conversationId,
            @RequestBody String message) {

        return chatService.chat(
                conversationId,
                message
        );
    }
    @GetMapping("/conversations")
    public List<Conversation> getAllConversations() {
        return chatService.getAllConversations();
    }
    @GetMapping("/conversations/{conversationId}/messages")
    public List<ChatMessage> getMessages(
            @PathVariable Long conversationId) {

        return chatService.getMessages(conversationId);
    }
    @PutMapping("/conversations/{conversationId}")
    public Conversation updateConversationTitle(
            @PathVariable Long conversationId,
            @RequestParam String title) {

        return chatService.updateConversationTitle(
                conversationId,
                title
        );
    }
    @DeleteMapping("/conversations/{conversationId}")
    public void deleteConversation(
            @PathVariable Long conversationId) {

        chatService.deleteConversation(conversationId);
    }
}