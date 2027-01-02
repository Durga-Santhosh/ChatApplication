package com.serviceImpl;

import java.util.List;

import com.entity.Conversation;
import com.entity.Messages;
import com.entity.User;

import com.repo.ConversationRepository;
import com.repo.MessageRepository;
import com.repo.UserRepository;
import com.service.MessageService;

public class MessageServiceImpl implements MessageService {

	MessageRepository messageRepository;
	ConversationRepository conversationRepository;
	UserRepository userRepository;

	@Override
	public Messages sendMessage(Long conversationId, Long senderId, String content) {

		Conversation conversation = conversationRepository.findById(conversationId)
				.orElseThrow(() -> new RuntimeException("Conversation not found"));

		User sender = userRepository.findById(senderId).orElseThrow(() -> new RuntimeException("Sender not found"));

		if (!conversation.getUser1().getId().equals(senderId) && !conversation.getUser2().getId().equals(senderId)) {

			throw new RuntimeException("Sender is not part of this conversation");
		}

		if (content == null || content.isBlank()) {
			throw new RuntimeException("Message cannot be empty");
		}

		Messages message = new Messages();
		message.setConversation(conversation);
		message.setSender(sender);
		message.setContent(content);

		return messageRepository.save(message);
	}

	@Override
	public List<Messages> getConversationMessages(Long conversationId) {
		return messageRepository.findByConversation_IdOrderBySentAtAsc(conversationId);

	}
}
