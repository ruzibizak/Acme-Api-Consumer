package com.example.acme_api_consumer.service;

import com.example.acme_api_consumer.dto.CreateParcelDto;
import com.example.acme_api_consumer.dto.ResponseParcelDto;
import com.example.acme_api_consumer.mapper.ParcelShopMapper;
import com.example.acme_api_consumer.model.ParcelShop;
import com.example.acme_api_consumer.repository.ParcelShopRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
@AllArgsConstructor
public class ParcelShopService {
 private final CreateParcelDto parcelShopApi;
    private  final ParcelShopRepository parcelShopRepository;
    private final ParcelShopMapper parcelShopMapper;
    //private final ParcelShopApi parcelShopApi;
    @Transactional
    public ResponseParcelDto createParcel(){
        CreateParcelDto request=parcelShopApi;

       ParcelShop parcelShop=parcelShopMapper.toEntity(request);
       parcelShopRepository.save(parcelShop);
      parcelShopMapper.toEntity(parcelShop);

    }



   }



