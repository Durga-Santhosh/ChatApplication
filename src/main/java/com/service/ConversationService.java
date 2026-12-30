package com.service;

import java.util.List;

import com.entity.Conversation;

public interface ConversationService {
	
	Conversation getConversation(Long user1Id,Long user2Id);
	
	Conversation getConversationById(Long Id);
	
	List<Conversation> getUserConversation(Long userId);
	

}
