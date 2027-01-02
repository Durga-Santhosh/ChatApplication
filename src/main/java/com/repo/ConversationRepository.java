package com.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.entity.Conversation;

@Repository
public interface ConversationRepository extends JpaRepository<Conversation, Long> {
	
	
    
    List<Conversation> findByUser1_IdOrUser2_Id(Long user1Id, Long user2Id);

    Optional<Conversation> findByUser1_IdAndUser2_Id(Long user1Id, Long user2Id);

}
