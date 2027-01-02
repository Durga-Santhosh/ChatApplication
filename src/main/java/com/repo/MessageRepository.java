package com.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.entity.Conversation;
import com.entity.Messages;
import com.entity.User;
import com.nimbusds.oauth2.sdk.Message;

@Repository

public interface MessageRepository extends JpaRepository<Messages, Long> {

	List<Messages> findByConversation_IdOrderBySentAtAsc(Long conversationId);

	List<Messages> findBySender_Id(Long senderId);

}
