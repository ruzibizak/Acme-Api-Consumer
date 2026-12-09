package com.example.acme_api_consumer.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collection;

@Entity
@Document(collection="user")
public class User {
    @Id
    Long id;
    String email;
    String firstname;
    String lastName;
    Boolean newsLetterOptin;
    LocalDateTime CreatedAt;
    String Username;
    String AccessToken;
    Integer experesIn;
    String refreshToken;



}
