package com.example.acme_api_consumer.dto;

import java.time.LocalDateTime;

public record LoginResponse(
        Long id,
        String email,
        String firstname,
        String lastName,
        Boolean newsLetterOptin,
        LocalDateTime CreatedAt,
        String Username,
        String AccessToken,
        Integer experesIn,
        String refreshToken
) {
}
