package com.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nimbusds.oauth2.sdk.Message;

@Repository

public interface MessageRepository extends JpaRepository<Message, Long>{

}
