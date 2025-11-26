package tn.esprit.spring.tpcafeeyaweslati.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.spring.tpcafeeyaweslati.Entities.Promotion;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PromotionRepository extends JpaRepository<Promotion, Long> {


    // 1.
    @Query(value = "SELECT * FROM promotion WHERE pourcentage = :pct", nativeQuery = true)
    List<Promotion> findByPourcentageNative(@Param("pct") double pct);

    // 2.
    @Query(value = "SELECT * FROM promotion WHERE date_debut = :start", nativeQuery = true)
    List<Promotion> findByStartDateNative(@Param("start") LocalDate start);

    // 3
    @Query(value = "SELECT * FROM promotion WHERE date_fin = :end", nativeQuery = true)
    List<Promotion> findByEndDateNative(@Param("end") LocalDate end);

    // 4
    @Query(value = "SELECT CASE WHEN COUNT(*)>0 THEN TRUE ELSE FALSE END FROM promotion WHERE pourcentage = :pct", nativeQuery = true)
    boolean existsByPourcentageNative(@Param("pct") double pct);

    // 5
    @Query(value = "SELECT COUNT(*) FROM promotion WHERE date_debut > :date", nativeQuery = true)
    long countStartingAfterNative(@Param("date") LocalDate date);

    // 6
    @Query(value = "SELECT * FROM promotion WHERE date_debut <= :date AND (date_fin IS NULL OR date_fin >= :date)", nativeQuery = true)
    List<Promotion> findActiveAtDateNative(@Param("date") LocalDate date);

    // 7
    @Query(value = "SELECT * FROM promotion WHERE pourcentage = :pct AND date_debut BETWEEN :start AND :end", nativeQuery = true)
    List<Promotion> findByPctAndStartBetweenNative(@Param("pct") double pct, @Param("start") LocalDate start, @Param("end") LocalDate end);

    // 8
    @Query(value = "SELECT * FROM promotion WHERE date_debut <= :date AND (date_fin IS NULL OR date_fin >= :date)", nativeQuery = true)
    List<Promotion> findValidAtDateNative(@Param("date") LocalDate date);

    // 9
    @Query(value = "SELECT * FROM promotion WHERE pourcentage IN (:p1, :p2) ORDER BY date_debut", nativeQuery = true)
    List<Promotion> findByPercentagesOrderedNative(@Param("p1") double p1, @Param("p2") double p2);

    // 10
    @Query(value = "SELECT * FROM promotion WHERE date_fin IS NULL OR date_fin >= CURRENT_DATE ORDER BY pourcentage", nativeQuery = true)
    List<Promotion> findActiveOrderedByPctNative();

    // 11
    @Query(value = "SELECT * FROM promotion WHERE date_fin IS NULL", nativeQuery = true)
    List<Promotion> findWithoutEndDateNative();

    // 12
    @Query(value = "SELECT * FROM promotion WHERE pourcentage IS NOT NULL", nativeQuery = true)
    List<Promotion> findWithPctNotNullNative();

    // 13
    @Query(value = "SELECT p.* FROM promotion p JOIN article a ON a.promotion_id = p.id WHERE p.id = :promoId", nativeQuery = true)
    List<Promotion> findWithArticlesNative(@Param("promoId") Long promoId);

    // 14
    @Query(value = "SELECT * FROM promotion WHERE date_fin IS NOT NULL AND date_fin < CURRENT_DATE", nativeQuery = true)
    List<Promotion> findExpiredNative();
}
