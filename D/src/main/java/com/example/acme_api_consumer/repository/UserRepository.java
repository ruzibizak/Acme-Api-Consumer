package com.example.acme_api_consumer.repository;

import com.example.acme_api_consumer.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User,Long> {
   boolean existsByEmail(String email);
}
