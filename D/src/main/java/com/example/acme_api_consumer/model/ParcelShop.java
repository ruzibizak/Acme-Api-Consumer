package com.example.acme_api_consumer.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Entity
@Document(collection="ParcelShop")
public class ParcelShop {
    @Id
    private String id;
    private String carrier ;
    private  String country;
    private  String county;
    private String City;
    private String post_code;
    private String adress;
    private int Lat;
    private int lng;
    private Integer radius;
    private Integer Limit;
    private String type;
}
