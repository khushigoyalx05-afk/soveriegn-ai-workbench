package com.example.sovereign_ai.repository;



import com.example.sovereign_ai.entity.Conversation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConversationRepository
        extends JpaRepository<Conversation, Long> {
}