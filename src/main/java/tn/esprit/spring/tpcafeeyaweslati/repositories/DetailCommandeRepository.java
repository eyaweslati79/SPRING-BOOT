package tn.esprit.spring.tpcafeeyaweslati.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.spring.tpcafeeyaweslati.Entities.DetailCommande;

public interface DetailCommandeRepository extends JpaRepository<DetailCommande,Long> {
}
