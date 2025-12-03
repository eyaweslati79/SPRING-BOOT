package tn.esprit.spring.tpcafeeyaweslati.Entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "cartes_fidelite")
@Getter @Setter @ToString
@EqualsAndHashCode(of = "idCarteFidelite")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CarteFidelite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_carte_fidelite")
    private Long idCarteFidelite;
    @Column(name = "points_accumules")
    private int pointsAccumules;
    @Column(name = "date_creation")
    private LocalDate dateCreation;
    @OneToOne(mappedBy = "carteFidelite")
    Client client;
}
