package tn.esprit.spring.tpcafeeyaweslati.Entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "details_commandes")
@Getter
@Setter
@ToString
@EqualsAndHashCode(of = "idDetailCommande")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DetailCommande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detail_commande")
    private Long idDetailCommande;
    @Column(name = "quantite_article")
    private int quantiteArticle;
    @Column(name = "sous_total_detail_article")
    private float sousTotalDetailArticle;
    @Column(name = "sous_total_detail_article_apres_promo")
    private float sousTotalDetailArticleApresPromo;
    @ManyToOne
    Commande commande;
    @ManyToOne
    Article article;

}
