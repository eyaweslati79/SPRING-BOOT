package tn.esprit.spring.tpcafeeyaweslati.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.spring.tpcafeeyaweslati.Entities.Commande;

public interface CommandeRepository extends JpaRepository<Commande,Long> {
}
