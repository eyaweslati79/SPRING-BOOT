package tn.esprit.spring.tpcafeeyaweslati.dto;
import jakarta.persistence.Column;
import lombok.*;
import tn.esprit.spring.tpcafeeyaweslati.Entities.Adresse;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdresseRequest {
    private String rue;
    private String ville;
    private int codePostal;
}
//public class AdresseRequest extends Adresse :Un DTO ne devrait jamais étendre l’entité. Les DTO sont indépendants