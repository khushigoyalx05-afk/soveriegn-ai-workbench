
package com.example.sovereign_ai.Service;

import com.example.sovereign_ai.entity.ChatMessage;
import com.example.sovereign_ai.entity.Conversation;
import com.example.sovereign_ai.repository.ChatMessageRepository;
import com.example.sovereign_ai.repository.ConversationRepository;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.stereotype.Service;

import reactor.core.publisher.Flux;

import java.util.ArrayList;
import java.util.List;

@Service
public class ChatService {

    private final ChatClient chatClient;
    private final ConversationRepository conversationRepository;
    private final ChatMessageRepository chatMessageRepository;

    public ChatService(
            ChatClient.Builder builder,
            ConversationRepository conversationRepository,
            ChatMessageRepository chatMessageRepository) {

        this.chatClient = builder.build();
        this.conversationRepository = conversationRepository;
        this.chatMessageRepository = chatMessageRepository;
    }

    private static final String SYSTEM_PROMPT = """
            You are an AI assistant running inside a private
            enterprise AI workbench.

            Answer the user's questions clearly and accurately.

            Do not claim to have access to information that
            has not been provided to you.

            Be concise but provide enough explanation to be useful.
            """;


    public Flux<String> chat(Long conversationId, String message) {

        // 1. Find conversation
        Conversation conversation =
                conversationRepository.findById(conversationId)
                        .orElseThrow(() ->
                                new RuntimeException("Conversation not found"));


        // 2. Get previous messages from database
        List<ChatMessage> databaseMessages =
                chatMessageRepository
                        .findByConversationIdOrderByIdAsc(conversationId);


        // 3. Convert database messages to Spring AI messages
        List<Message> history = new ArrayList<>();

        for (ChatMessage chatMessage : databaseMessages) {

            if (chatMessage.getRole().equals("USER")) {

                history.add(
                        new UserMessage(chatMessage.getContent())
                );

            } else if (chatMessage.getRole().equals("ASSISTANT")) {

                history.add(
                        new AssistantMessage(chatMessage.getContent())
                );
            }
        }


        // 4. Save user's message
        ChatMessage userMessage = new ChatMessage();

        userMessage.setRole("USER");
        userMessage.setContent(message);
        userMessage.setConversation(conversation);

        chatMessageRepository.save(userMessage);


        // 5. Add current message to AI history
        history.add(new UserMessage(message));


        // 6. Store complete AI response
        StringBuilder fullResponse = new StringBuilder();


        // 7. Call local Qwen model
        return chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .messages(history)
                .stream()
                .content()

                .doOnNext(fullResponse::append)

                .doOnComplete(() -> {

                    ChatMessage assistantMessage =
                            new ChatMessage();

                    assistantMessage.setRole("ASSISTANT");
                    assistantMessage.setContent(
                            fullResponse.toString()
                    );
                    assistantMessage.setConversation(conversation);

                    chatMessageRepository.save(assistantMessage);
                });
    }


    public Conversation createConversation(String title) {

        Conversation conversation =
                new Conversation(title);

        return conversationRepository.save(conversation);
    }
    public List<Conversation> getAllConversations() {
        return conversationRepository.findAll();
    }

    public List<ChatMessage> getMessages(Long conversationId) {

        return chatMessageRepository
                .findByConversationIdOrderByIdAsc(conversationId);
    }

    public Conversation updateConversationTitle(
            Long conversationId,
            String title) {

        Conversation conversation =
                conversationRepository.findById(conversationId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Conversation not found"
                                ));

        conversation.setTitle(title);

        return conversationRepository.save(conversation);
    }


    public void deleteConversation(Long conversationId) {

        Conversation conversation =
                conversationRepository.findById(conversationId)
                        .orElseThrow(() ->
                                new RuntimeException("Conversation not found"));

        // Delete all messages first
        List<ChatMessage> messages =
                chatMessageRepository
                        .findByConversationIdOrderByIdAsc(conversationId);

        chatMessageRepository.deleteAll(messages);

        // Delete conversation
        conversationRepository.delete(conversation);
    }
}