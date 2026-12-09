package com.example.acme_api_consumer.service;

import com.example.acme_api_consumer.model.ParcelShop;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
@Service
@AllArgsConstructor
public class ParcelShopApi {
    private  final RestClient restclient;
    @Bean
    public ParcelShop parcelShop(){
        return restclient.get().uri("https://staging-developer.ubsend.io/api-reference-internal#api-ParcelShop-getParcelShops")
                .retrieve()
                .body(ParcelShop.class);

    }
}
