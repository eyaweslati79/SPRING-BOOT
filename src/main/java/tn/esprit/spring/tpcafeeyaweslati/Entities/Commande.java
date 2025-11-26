package tn.esprit.spring.tpcafeeyaweslati.Entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "commandes")
@Getter
@Setter
@ToString
@EqualsAndHashCode(of = "idCommande")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Commande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_commande")
    private Long idCommande;
    @Column(name = "date_commande")
    private LocalDate dateCommande;
    @Column(name = "total_commande")
    private float totalCommande;
    @Enumerated(EnumType.ORDINAL)
    @Column(name = "status_commande")
    private StatusCommande statusCommande;
    @OneToMany(mappedBy = "commande")
    List<DetailCommande> detailCommandes;
    @ManyToOne
    Client client;
}
