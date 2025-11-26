package tn.esprit.spring.tpcafeeyaweslati.Entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "adresses")
@Getter
@Setter
@ToString
@EqualsAndHashCode(of = "idAdresse")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Adresse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAdresse;
    @Column(name = "rue", length = 150)
    private String rue;
    @Column(name = "ville", nullable = false, length = 100)
    private String ville;
    @Column(name = "code_postal", nullable = false)
    private int codePostal;
}
