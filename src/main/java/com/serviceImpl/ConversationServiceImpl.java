package com.serviceImpl;

import java.util.List;


import com.entity.Conversation;
import com.entity.User;
import com.repo.ConversationRepository;
import com.repo.UserRepository;
import com.service.ConversationService;

public class ConversationServiceImpl implements ConversationService {
	ConversationRepository conversationRepository;
     UserRepository userRepository;

	@Override
	public Conversation createConversation(Long user1Id, Long user2Id) {

		if (user1Id.equals(user2Id)) {
			throw new RuntimeException("Cannot chat with yourself");
		}

		Long firstId = Math.min(user1Id, user2Id);
		Long secondId = Math.max(user1Id, user2Id);

		var existing = conversationRepository.findByUser1_IdAndUser2_Id(firstId, secondId);

		if (existing.isPresent()) {
			return existing.get();
		}

		User user1 = userRepository.findById(firstId).orElseThrow(() -> new RuntimeException("User 1 not found"));

		User user2 = userRepository.findById(secondId).orElseThrow(() -> new RuntimeException("User 2 not found"));

		Conversation conversation = new Conversation();
		conversation.setUser1(user1);
		conversation.setUser2(user2);

		return conversationRepository.save(conversation);
	}

	@Override
	public Conversation getConversationById(Long id) {

		return conversationRepository.findById(id).orElseThrow(() -> new RuntimeException("Conversation not found"));
	}

	@Override
	public List<Conversation> getUserConversation(Long userId) {
		return conversationRepository.findByUser1_IdOrUser2_Id(userId, userId);
	}

}
