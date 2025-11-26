package tn.esprit.spring.tpcafeeyaweslati.Entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "promotions")
@Getter
@Setter
@ToString
@EqualsAndHashCode(of = "idPromotion")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Promotion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_promotion")
    private Long idPromotion;
    @Column(name = "pourcentage_promo")
    private String pourcentagePromo;
    @Column(name = "date_debut_promo")
    private LocalDate dateDebutPromo;
    @Column(name = "date_fin_promo")
    private LocalDate dateFinPromo;
    @ManyToMany(mappedBy = "promotions",cascade = CascadeType.ALL)
    private Set<Article> articles;
}
