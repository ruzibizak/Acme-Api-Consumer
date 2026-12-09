package com.example.acme_api_consumer.Controller;

import com.example.acme_api_consumer.dto.CreateParcelDto;
import com.example.acme_api_consumer.dto.ResponseParcelDto;
import com.example.acme_api_consumer.service.ParcelShopApi;
import com.example.acme_api_consumer.service.ParcelShopService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ParcelShop")
@RequiredArgsConstructor
public class ParcelShop {
   private final ParcelShopService parcelShopService;
    private final ParcelShopApi parcelShopApi;
    @PostMapping
    public ResponseEntity<ResponseParcelDto> createParcelShop(@RequestBody CreateParcelDto request){parcelShopService.createParcel();
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(parcelShopService.createParcel());

    }
}
