package com.example.acme_api_consumer.mapper;

import com.example.acme_api_consumer.dto.CreateParcelDto;
import com.example.acme_api_consumer.model.ParcelShop;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.springframework.stereotype.Component;

@Component
@Mapper(componentModel= MappingConstants.ComponentModel.SPRING)
public interface ParcelShopMapper {
    ParcelShop toResponse(CreateParcelDto parcelDto);
    CreateParcelDto toEntity(ParcelShop request);



}
