package com.example.authentication.tp_springdatarest;

import com.example.authentication.tp_springdatarest.enums.Genre;
import com.example.authentication.tp_springdatarest.model.Etudiant;
import com.example.authentication.tp_springdatarest.repositories.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class TpSpringDataRestApplication implements CommandLineRunner {
    @Autowired
    EtudiantRepository etudiantRepository;

    @Override
    public void run(String... args) throws Exception {
        Etudiant et1 = Etudiant.builder()
                .nom("Oum")
                .prenom("Oumaima")
                .genre(Genre.FEMME)
                .build();
        etudiantRepository.save(et1);
        Etudiant et2 = Etudiant.builder()
                .nom("Raihan")
                .prenom("Kenza")
                .genre(Genre.FEMME)
                .build();
        etudiantRepository.save(et2);
        Etudiant et3 = Etudiant.builder()
                .nom("Bourizi")
                .prenom("Salma")
                .genre(Genre.FEMME)
                .build();
        etudiantRepository.save(et3);
    }
    public static void main(String[] args) {
        SpringApplication.run(TpSpringDataRestApplication.class, args);
    }
}