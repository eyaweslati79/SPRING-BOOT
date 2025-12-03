package tn.esprit.spring.tpcafeeyaweslati.repositories;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.repository.query.Param;
import tn.esprit.spring.tpcafeeyaweslati.Entities.CarteFidelite;

import java.time.LocalDate;
import java.util.List;
@Repository
public interface CarteFideliteRepository extends JpaRepository<CarteFidelite, Long> {

    @Query("SELECT c FROM CarteFidelite c WHERE c.pointsAccumules = :points")
    List<CarteFidelite> findByelpoinnet(@Param("points") int points);

    @Query("SELECT c FROM CarteFidelite c WHERE c.dateCreation = :date")
    List<CarteFidelite> findByCreationDate(@Param("date") LocalDate date);

    @Query("SELECT COUNT(c) FROM CarteFidelite c WHERE c.pointsAccumules > :x")
    long countWithMoreThanPoints(@Param("x") int x);

    @Modifying
    @Transactional
    @Query("DELETE FROM CarteFidelite c WHERE c.dateCreation < :date")
    void deleteCreatedBefore(@Param("date") LocalDate date);

    @Query("SELECT c FROM CarteFidelite c WHERE c.pointsAccumules BETWEEN :min AND :max AND c.dateCreation > :after")
    List<CarteFidelite> findPointsBetweenCreatedAfter(@Param("min") int min, @Param("max") int max, @Param("after") LocalDate after);

    @Query("SELECT c FROM CarteFidelite c WHERE c.pointsAccumules >= :x ORDER BY c.dateCreation")
    List<CarteFidelite> findAtLeastPointsOrderedByCreation(@Param("x") int x);

    @Query("SELECT c FROM CarteFidelite c WHERE c.dateCreation BETWEEN :start AND :end")
    List<CarteFidelite> findCreatedBetween(@Param("start") LocalDate start, @Param("end") LocalDate end);

    @Query("SELECT c FROM CarteFidelite c WHERE c.pointsAccumules <= :few OR c.dateCreation < :date")
    List<CarteFidelite> findFewPointsOrCreatedBefore(@Param("few") int few, @Param("date") LocalDate date);

    @Query("SELECT c FROM CarteFidelite c WHERE c.pointsAccumules = (SELECT MAX(x.pointsAccumules) FROM CarteFidelite x)")
    CarteFidelite findCardWithMaxPoints();

    @Query("SELECT c FROM CarteFidelite c WHERE c.dateCreation IS NULL")
    List<CarteFidelite> findWithoutCreationDate();

    @Query("SELECT c FROM CarteFidelite c WHERE c.pointsAccumules IS NOT NULL")
    List<CarteFidelite> findWithPointsNotNull();

    @Query("SELECT c FROM CarteFidelite c WHERE c.client.nom = :nom AND c.client.prenom = :prenom")
    List<CarteFidelite> findByClientName(@Param("nom") String nom, @Param("prenom") String prenom);

    @Query("SELECT c FROM CarteFidelite c ORDER BY c.pointsAccumules DESC")
    List<CarteFidelite> findTopByPointsDesc(Pageable pageable);
}
