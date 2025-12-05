package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
@EnableFeignClients

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}
    @Bean
    CommandLineRunner initialiserBaseH2(VoitureRepository voitureRepository, ClientService clientService){
        return args -> {
            // Appelez le service client pour vérifier qu'il fonctionne
            Client c1 = clientService.clientById(2L);
            Client c2 = clientService.clientById(1L);

            System.out.println("**************************");
            System.out.println("Id est :" + c2.getId());
            System.out.println("Nom est :" + c2.getNom());
            System.out.println("**************************");
            System.out.println("**************************");
            System.out.println("Id est :" + c1.getId());
            System.out.println("Nom est :" + c1.getNom());
            System.out.println("Age est :" + c1.getAge());
            System.out.println("**************************");

            // Sauvegardez les voitures avec seulement les IDs des clients
            voitureRepository.save(new Voiture("Toyota", "A 25 333", "Corolla", c2.getId()));
            voitureRepository.save(new Voiture("Renault", "B 6 3456", "Megane", c2.getId()));
            voitureRepository.save(new Voiture("Peugeot", "A 55 4444", "301", c1.getId()));
        };
    }

}
