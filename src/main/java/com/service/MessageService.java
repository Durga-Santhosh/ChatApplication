package com.service;

import java.util.List;

import com.entity.Messages;

public interface MessageService {
	Messages sendMessage(Long conversationId,Long senderId,String content);
	
	List<Messages> getConversationMessages(Long conversationId);

}
