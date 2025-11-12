package org.sid.tpspringdatarest.dtos;

import org.sid.tpspringdatarest.enums.Genre;

public record EtudiantDTO(
        String nom,
        String prenom,
        Genre genre,
        Long centreId
) { }
