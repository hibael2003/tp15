package com.example.banqueservice;

import com.example.banqueservice.entities.Compte;
import com.example.banqueservice.entities.Transaction;
import com.example.banqueservice.enums.TypeCompte;
import com.example.banqueservice.enums.TypeTransaction;
import com.example.banqueservice.repositories.CompteRepository;
import com.example.banqueservice.repositories.TransactionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

@SpringBootApplication
public class Tp15Application {

    public static void main(String[] args) {
        SpringApplication.run(Tp15Application.class, args);
    }

    @Bean
    CommandLineRunner start(CompteRepository compteRepository, TransactionRepository transactionRepository) {
        return args -> {
            Compte c1 = compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.COURANT));
            Compte c2 = compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.EPARGNE));

            transactionRepository.save(new Transaction(null, 1000, new Date(), TypeTransaction.DEPOT, c1));
            transactionRepository.save(new Transaction(null, 500, new Date(), TypeTransaction.RETRAIT, c1));
            transactionRepository.save(new Transaction(null, 2000, new Date(), TypeTransaction.DEPOT, c2));
        };
    }

}
