package tn.esprit.spring.tpcafeeyaweslati.dto;
import jakarta.persistence.Column;

import lombok.*;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class AdresseResponse {
    private String rue;
    private String ville;
    private int codePostal;
}
