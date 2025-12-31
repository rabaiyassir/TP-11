package ma.rest.tp11_spring_data_rest;

import ma.rest.tp11_spring_data_rest.entities.Client;
import ma.rest.tp11_spring_data_rest.entities.Compte;
import ma.rest.tp11_spring_data_rest.repositories.ClientRepository;
import ma.rest.tp11_spring_data_rest.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

import java.util.Date;

@SpringBootApplication
public class Tp11SpringDataRestApplication {

    public static void main(String[] args) {
        SpringApplication.run(Tp11SpringDataRestApplication.class, args);
    }

    @Bean
    CommandLineRunner start(CompteRepository compteRepository, ClientRepository clientRepository,
            RepositoryRestConfiguration restConfiguration) {
        return args -> {
            restConfiguration.exposeIdsFor(Compte.class);

            Client client1 = clientRepository.save(new Client(null, "Amal", null, null));
            Client client2 = clientRepository.save(new Client(null, "Ali", null, null));

            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.EPARGNE, client1));
            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.COURANT, client1));
            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.EPARGNE, client2));

            compteRepository.findAll().forEach(account -> {
                System.out.println(account.toString());
            });
        };
    }
}
