package tn.esprit.spring.tpcafeeyaweslati.Entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "clients")
@Getter
@Setter
@ToString
@EqualsAndHashCode(of = "idClient")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_client")
    private Long idClient;
    @Column(name = "nom")
    private String nom;
    @Column(name = "prenom")
    private String prenom;
    @Column(name = "date_naissance")
    private LocalDate dateNaissance;
    @OneToOne
    Adresse adresse;
    @OneToOne
    private CarteFidelite carteFidelite;
    @OneToMany (mappedBy ="client")
    List<Commande> commandes;



}