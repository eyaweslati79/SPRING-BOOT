package tn.esprit.spring.tpcafeeyaweslati.Entities;
import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "articles")
@Getter
@Setter
@Builder
@ToString
@EqualsAndHashCode(of = "idArticle")
@NoArgsConstructor
@AllArgsConstructor
public class Article {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_article")
    private Long idArticle;
    @Column(name = "nom_article")
    private String nomArticle;
    @Column(name = "prix_article")
    private float prixArticle;
    @Enumerated(EnumType.ORDINAL)
    @Column(name = "type_article")
    private TypeArticle typeArticle;
    @OneToMany (mappedBy ="article")
    List<DetailCommande> detailCommandes;
    @ManyToMany(cascade = CascadeType.ALL)
    private List<Promotion> promotions;
}