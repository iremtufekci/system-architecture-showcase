// single-file-monolith/SingleFileMonolithApplication.java
package com.bookverse.single_file_monolith;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean; // Gerekli import
import org.springframework.web.client.RestTemplate; // Gerekli import

@SpringBootApplication
public class SingleFileMonolithApplication {
    public static void main(String[] args) {
        SpringApplication.run(SingleFileMonolithApplication.class, args);
    }

    // KRİTİK ÇÖZÜM: RestTemplate'i Spring'in yönetimine (Bean'e) ekliyoruz.
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}