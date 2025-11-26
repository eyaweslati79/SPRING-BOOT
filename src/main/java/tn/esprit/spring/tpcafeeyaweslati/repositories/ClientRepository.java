
package tn.esprit.spring.tpcafeeyaweslati.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.spring.tpcafeeyaweslati.Entities.Client;
import tn.esprit.spring.tpcafeeyaweslati.Entities.StatusCommande;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ClientRepository extends JpaRepository<Client, Long> {

    List<Client> findByNom(String nom);

    List<Client> findByPrenom(String prenom);

    Optional<Client> findByNomAndPrenom(String nom, String prenom);

    boolean existsByNom(String nom);

    long countByDateNaissanceAfter(LocalDate date);

    List<Client> findByNomContainingOrPrenomContaining(String nomPart, String prenomPart);

    List<Client> findByNomContainingAndPrenomContaining(String nomPart, String prenomPart);

    List<Client> findByDateNaissanceBetween(LocalDate start, LocalDate end);

    List<Client> findByNomStartingWithAndDateNaissanceBefore(String prefix, LocalDate beforeDate);

    List<Client> findByAdresseVille(String ville);

    List<Client> findByNomContainingOrderByPrenomAsc(String namePart);

    List<Client> findByNomContainingOrderByPrenomDesc(String namePart);

    List<Client> findByNomStartingWith(String prefix);

    List<Client> findByPrenomEndingWith(String suffix);

    List<Client> findByDateNaissanceIsNull();

    List<Client> findByAdresseIsNotNull();

    List<Client> findByAdresseVilleIn(List<String> villes);

    List<Client> findByPtsAccumulesGreaterThan(Integer value);

    List<Client> findByPtsAccumulesGreaterThanEqual(Integer value);

    List<Client> findByPtsAccumulesBetween(Integer start, Integer end);

    List<Client> findByCommandesArticlesNom(String articleName);

    List<Client> findByNomContainingAndCommandesArticlesType(String namePart, String articleType);


}































//    @Override
//    //keyword
//    List<Client> getbyAdresseCodePostale(int code);
//    //JPQL
//    @Query("select c from client c where c.adresse.codePostal")
//    List<Client> getcodejpql (int code);
//    //fel sql nemchi nekhou esm  el attribut mel base !!!!
//    //ki tabda chtaaml relation one to many nekhdem bel keyword ou SQL
//
//    //recuperer les client qui on des commande dont leurs status PEP
//
//    //keyword
//    List<Client> readByCommandesStatusCommande(StatusCommande commandesStatusCommande);
//    //jpql
//    //sql

