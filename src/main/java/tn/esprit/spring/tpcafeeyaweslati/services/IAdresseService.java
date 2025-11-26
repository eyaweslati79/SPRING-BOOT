    package tn.esprit.spring.tpcafeeyaweslati.services;

    import tn.esprit.spring.tpcafeeyaweslati.dto.AdresseRequest;
    import tn.esprit.spring.tpcafeeyaweslati.dto.AdresseResponse;

    import java.util.List;

    public interface IAdresseService {

        AdresseResponse addAdresse(AdresseRequest a);

        List<AdresseRequest> saveAdresse(List<AdresseRequest> adresses);

        AdresseResponse selectAdresseByIdWithGet(Long id);

        AdresseResponse selectAdresseByIdWithOrElse(Long id);

        List<AdresseResponse> selectAllAdresse();

        void deleteAdresse(AdresseRequest adresse);

        void deleteAllAdresse();

        void deleteAdresseById(Long id);

        long countingAdresse();

        boolean verifAdresseById(Long id);
    }
