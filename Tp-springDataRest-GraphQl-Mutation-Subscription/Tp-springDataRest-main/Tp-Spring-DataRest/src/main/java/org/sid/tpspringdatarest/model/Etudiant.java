package org.sid.tpspringdatarest.model;


import jakarta.persistence.*;
import lombok.*;
import org.sid.tpspringdatarest.enums.Genre;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Etudiant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String prenom;
    private int age;

    @Enumerated(EnumType.STRING)
    private Genre genre;

    @ManyToOne
    @JoinColumn(name = "id_centre")
    private Centre centre;
}