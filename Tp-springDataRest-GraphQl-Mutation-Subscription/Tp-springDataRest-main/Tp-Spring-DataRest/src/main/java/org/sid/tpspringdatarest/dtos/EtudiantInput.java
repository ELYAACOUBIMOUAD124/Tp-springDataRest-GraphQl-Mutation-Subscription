package org.sid.tpspringdatarest.dtos;

import lombok.Data;
import org.sid.tpspringdatarest.enums.Genre;

@Data
public class EtudiantInput {
    private String nom;
    private String prenom;
    private int age;
    private Genre genre;
    private Long centreId;
}
