    package tn.esprit.spring.tpcafeeyaweslati.services;

    import lombok.AllArgsConstructor;
    import tn.esprit.spring.tpcafeeyaweslati.Entities.Adresse;
    import tn.esprit.spring.tpcafeeyaweslati.mappers.AdresseMapper;
    import org.springframework.stereotype.Service;
    import tn.esprit.spring.tpcafeeyaweslati.dto.AdresseRequest;
    import tn.esprit.spring.tpcafeeyaweslati.dto.AdresseResponse;
    import tn.esprit.spring.tpcafeeyaweslati.repositories.AdresseRepository;

    import java.util.List;
    import java.util.stream.Collectors;


    @Service
    @AllArgsConstructor
    public class AdresseService implements IAdresseService {
        private AdresseRepository adresseRepository;
        private AdresseMapper mapper;

        @Override
        public AdresseResponse addAdresse(AdresseRequest a) {
            Adresse adresse = mapper.toEntity(a);
            adresse=adresseRepository.save(adresse);
            AdresseResponse ad = mapper.toDTO(adresse);
            return ad;
        }

        @Override
        public List<AdresseRequest> saveAdresse(List<AdresseRequest> adresses) {
            List<Adresse> adresseEntities = adresses.stream()
                    .map(mapper::toEntity)
                    .collect(Collectors.toList());
            adresseEntities=adresseRepository.saveAll(adresseEntities);
            return adresseEntities.stream()
                    .map(mapper::toDto)
                    .collect(Collectors.toList());
        }

        @Override
        public AdresseResponse selectAdresseByIdWithGet(Long id) {
            Adresse adresse = adresseRepository.findById(id).get();
            return mapper.toDTO(adresse);
        }

        @Override
        public AdresseResponse selectAdresseByIdWithOrElse(Long id) {
            Adresse adresseTest = Adresse.builder()
                    .idAdresse(1L)
                    .rue("Rue inconnue")
                    .ville("Ville inconnue")
                    .codePostal(0)
                    .build();

            Adresse adresse = adresseRepository.findById(id).orElse(adresseTest);
            return mapper.toDTO(adresse);
        }

        @Override
        public List<AdresseResponse> selectAllAdresse() {
            return adresseRepository.findAll().stream()
                    .map(mapper::toDTO)
                    .collect(Collectors.toList());
        }

        @Override
        public void deleteAdresse(AdresseRequest adresse) {
            Adresse adresseEntity = mapper.toEntity(adresse);
            adresseRepository.delete(adresseEntity);
        }

        @Override
        public void deleteAllAdresse() {
            adresseRepository.deleteAll();
        }

        @Override
        public void deleteAdresseById(Long id) {
            adresseRepository.deleteById(id);
        }

        @Override
        public long countingAdresse() {
            return adresseRepository.count();
        }

        @Override
        public boolean verifAdresseById(Long id) {
            return adresseRepository.existsById(id);
        }
    }
