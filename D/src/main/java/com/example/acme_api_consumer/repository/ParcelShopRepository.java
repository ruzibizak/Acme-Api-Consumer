package com.example.acme_api_consumer.repository;

import com.example.acme_api_consumer.model.ParcelShop;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ParcelShopRepository extends MongoRepository<ParcelShop,Long> {
}
