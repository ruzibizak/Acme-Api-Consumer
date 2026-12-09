package com.example.acme_api_consumer.Configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientconfig {
@Bean
    public RestClient restClient(RestClient.Builder builder){
    return builder.build();


}


}
