package com.example.acme_api_consumer.dto;

public record ResponseParcelDto(
         String id,
        String carrier ,
        String country,
        String county,
        String City,
        String post_code,
        String adress,
        int Lat,
        int lng,
         Integer radius,
        Integer Limit,
        String type
) {
}
