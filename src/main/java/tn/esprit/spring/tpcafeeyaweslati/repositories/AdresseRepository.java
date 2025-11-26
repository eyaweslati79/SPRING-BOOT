
package tn.esprit.spring.tpcafeeyaweslati.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.spring.tpcafeeyaweslati.Entities.Adresse;

import java.util.List;

@Repository
public interface AdresseRepository extends JpaRepository<Adresse, Long> {

    List<Adresse> findByVille(String ville);

    List<Adresse> findByCodePostal(int codePostal);

    long countByVille(String ville);

    void deleteByVille(String ville);

    List<Adresse> findByVilleAndCodePostal(String ville, int codePostal);

    List<Adresse> findByRueContainingIgnoreCase(String keyword);

    List<Adresse> findByVilleIn(List<String> villes);

    List<Adresse> findByCodePostalBetween(int start, int end);

    List<Adresse> findByCodePostalGreaterThan(int codePostal);

    List<Adresse> findByCodePostalGreaterThanEqual(int codePostal);

    List<Adresse> findByCodePostalLessThan(int codePostal);

    List<Adresse> findByCodePostalLessThanEqual(int codePostal);

    List<Adresse> findByVilleAndRueStartingWithOrderByCodePostalAsc(String ville, String prefix);

    List<Adresse> findByRueStartingWith(String prefix);

    List<Adresse> findByVilleEndingWith(String suffix);

    List<Adresse> findByRueIsNull();

    List<Adresse> findByVilleIsNotNull();
}
