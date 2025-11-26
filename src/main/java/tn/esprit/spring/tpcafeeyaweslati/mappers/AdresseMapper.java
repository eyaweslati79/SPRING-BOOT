package tn.esprit.spring.tpcafeeyaweslati.mappers;


import org.mapstruct.Mapper;
import tn.esprit.spring.tpcafeeyaweslati.Entities.Adresse;
import tn.esprit.spring.tpcafeeyaweslati.dto.AdresseRequest;
import tn.esprit.spring.tpcafeeyaweslati.dto.AdresseResponse;

@Mapper (componentModel = "spring")
public interface AdresseMapper {
    Adresse toEntity(AdresseRequest adresseRequest);
    AdresseRequest toDto(Adresse adresse);

    AdresseResponse toDTO(Adresse adresse);
}
    