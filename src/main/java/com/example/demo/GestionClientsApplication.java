package com.example.demo;

import com.example.demo.entities.Client;
import com.example.demo.repositories.ClientRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GestionClientsApplication {


    public static void main(String[] args) {
        SpringApplication.run(GestionClientsApplication.class, args);
    }
    @Bean
    CommandLineRunner start(ClientRepository clientRepository) {
        return args -> {
         clientRepository.save(Client.builder()
                         .nom("Elmahdi")
                         .age(22)
                 .build());
            clientRepository.save(Client.builder()
                    .nom("Douaa")
                    .age(20)
                    .build());
            clientRepository.findAll().forEach(c  -> System.out.println(c));
        };
    }}
