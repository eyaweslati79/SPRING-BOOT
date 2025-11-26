package tn.esprit.spring.tpcafeeyaweslati.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.spring.tpcafeeyaweslati.Entities.Commande;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface CommandeRepository extends JpaRepository<Commande, Long> {

    // NOTE: adapter les noms de colonnes/table si votre schéma est différent (`commande`, `statut`, `date_commande`, `total`)

    // 1. Trouver les commandes par statut
    @Query(value = "SELECT * FROM commande WHERE statut = :statut", nativeQuery = true)
    List<Commande> findByStatutNative(String statut);

    // 2. Trouver les commandes par date exacte
    @Query(value = "SELECT * FROM commande WHERE date_commande = :date", nativeQuery = true)
    List<Commande> findByDateExactNative(LocalDate date);

    // 3. Compter les commandes par statut
    @Query(value = "SELECT COUNT(*) FROM commande WHERE statut = :statut", nativeQuery = true)
    long countByStatutNative(String statut);

    // 4. Supprimer les commandes antérieures à une date
    @Modifying
    @Transactional
    @Query(value = "DELETE FROM commande WHERE date_commande < :date", nativeQuery = true)
    void deleteBeforeDateNative(LocalDate date);

    // 5. Trouver les commandes entre deux dates avec un statut spécifique
    @Query(value = "SELECT * FROM commande WHERE date_commande BETWEEN :start AND :end AND statut = :statut", nativeQuery = true)
    List<Commande> findBetweenDatesWithStatutNative(LocalDate start, LocalDate end, String statut);

    // 6. Trouver les commandes avec un total supérieur à un montant et un statut différent
    @Query(value = "SELECT * FROM commande WHERE total > :amount AND statut <> :statut", nativeQuery = true)
    List<Commande> findWithTotalGreaterAndStatutNotNative(BigDecimal amount, String statut);

    // 7. Trouver les commandes avec certains statuts, triées par date
    @Query(value = "SELECT * FROM commande WHERE statut IN (:s1, :s2) ORDER BY date_commande", nativeQuery = true)
    List<Commande> findWithSpecificStatutsOrderedNative(String s1, String s2);

    // 8. Trouver les commandes avant une date avec un total dans une plage
    @Query(value = "SELECT * FROM commande WHERE date_commande < :date AND total BETWEEN :min AND :max", nativeQuery = true)
    List<Commande> findBeforeDateWithTotalRangeNative(LocalDate date, BigDecimal min, BigDecimal max);

    // 9. Trouver les commandes où le statut se termine par une lettre spécifique
    @Query(value = "SELECT * FROM commande WHERE statut LIKE CONCAT('%', :lastChar)", nativeQuery = true)
    List<Commande> findWhereStatutEndsWithNative(String lastChar);

    // 10. Trouver les commandes sans statut renseigné (NULL or empty)
    @Query(value = "SELECT * FROM commande WHERE statut IS NULL OR statut = ''", nativeQuery = true)
    List<Commande> findWithoutStatutNative();

    // 11. Trouver les commandes avec un total renseigné (non NULL)
    @Query(value = "SELECT * FROM commande WHERE total IS NOT NULL", nativeQuery = true)
    List<Commande> findWithTotalNotNullNative();

    // 12. Trouver les commandes avec leurs détails et client (join natif, adapter noms de tables)
    @Query(value = "SELECT c.* FROM commande c JOIN client cl ON c.client_id = cl.id WHERE cl.id = :clientId", nativeQuery = true)
    List<Commande> findByClientWithDetailsNative(Long clientId);

    // 13. Trouver le top 3 des commandes les plus récentes
    @Query(value = "SELECT * FROM commande ORDER BY date_commande DESC LIMIT 3", nativeQuery = true)
    List<Commande> findTop3MostRecentNative();
}
