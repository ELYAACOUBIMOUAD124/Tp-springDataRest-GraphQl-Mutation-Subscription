package org.sid.tpspringdatarest;

import org.sid.tpspringdatarest.model.Centre;

import org.sid.tpspringdatarest.enums.Genre;
import org.sid.tpspringdatarest.model.Etudiant;
import org.sid.tpspringdatarest.repository.CentreRepository;
import org.sid.tpspringdatarest.repository.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class TpSpringDataRestApplication implements CommandLineRunner {

    @Autowired
    private EtudiantRepository etudiantRepository;

    @Autowired
    private CentreRepository centreRepository;

    public static void main(String[] args) {
        SpringApplication.run(TpSpringDataRestApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Centre c1 = Centre.builder().nomCentre("Centre Casablanca").adresse("Bd Zerktouni").build();
        Centre c2 = Centre.builder().nomCentre("Centre Rabat").adresse("Avenue Mohammed V").build();
        centreRepository.saveAll(List.of(c1, c2));

        Etudiant e1 = Etudiant.builder().nom("Adnani").prenom("Morad").age(23).genre(Genre.Homme).centre(c1).build();
        Etudiant e2 = Etudiant.builder().nom("Safi").prenom("Laila").age(21).genre(Genre.Femme).centre(c2).build();
        etudiantRepository.saveAll(List.of(e1, e2));
    }
}

