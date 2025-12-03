package tn.esprit.spring.tpcafeeyaweslati.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.spring.tpcafeeyaweslati.Entities.Article;
import tn.esprit.spring.tpcafeeyaweslati.Entities.TypeArticle;

import java.time.LocalDate;
import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Long> {

    @Query("SELECT a FROM Article a WHERE a.nomArticle = :nom")
    List<Article> findByNomExact(@Param("nom") String nom);

    @Query("SELECT a FROM Article a WHERE a.typeArticle = :type")
    List<Article> findByType(@Param("type") TypeArticle type);

    @Query("SELECT a FROM Article a WHERE a.prixArticle = :prix")
    List<Article> findByPrixExact(@Param("prix") float prix);

    @Query("SELECT CASE WHEN COUNT(a) > 0 THEN true ELSE false END FROM Article a WHERE a.nomArticle = :nom")
    boolean existsByNom(@Param("nom") String nom);

    @Query("SELECT COUNT(a) FROM Article a WHERE a.typeArticle = :type")
    long countByType(@Param("type") TypeArticle type);

    @Query("SELECT a FROM Article a WHERE LOWER(a.nomArticle) LIKE CONCAT('%', LOWER(:word), '%') AND a.typeArticle = :type")
    List<Article> findByNomContainsAndType(@Param("word") String word, @Param("type") TypeArticle type);

    @Query("SELECT a FROM Article a WHERE a.prixArticle BETWEEN :min AND :max AND a.typeArticle IN :types")
    List<Article> findByPrixBetweenAndTypes(@Param("min") float min, @Param("max") float max, @Param("types") List<TypeArticle> types);

    @Query("SELECT a FROM Article a WHERE LOWER(a.nomArticle) LIKE CONCAT(LOWER(:prefix), '%') ORDER BY a.prixArticle")
    List<Article> findByNomStartingWithIgnoreCaseOrderByPrix(@Param("prefix") String prefix);

    @Query("SELECT a FROM Article a WHERE a.typeArticle = :type AND a.prixArticle <= :max")
    List<Article> findByTypeAndMaxPrix(@Param("type") TypeArticle type, @Param("max") float max);

    @Query("SELECT a FROM Article a WHERE a.nomArticle = :nom OR a.typeArticle = :type ORDER BY a.prixArticle DESC")
    List<Article> findByNomOrTypeOrderByPrixDesc(@Param("nom") String nom, @Param("type") TypeArticle type);

    @Query("SELECT a FROM Article a WHERE a.nomArticle LIKE CONCAT(:prefix, '%')")
    List<Article> findByNomStartingWith(@Param("prefix") String prefix);

    @Query("SELECT a FROM Article a WHERE a.nomArticle LIKE CONCAT('%', :suffix)")
    List<Article> findByNomEndingWith(@Param("suffix") String suffix);

    @Query("SELECT a FROM Article a WHERE a.typeArticle IS NULL")
    List<Article> findWithoutType();

    @Query("SELECT a FROM Article a WHERE a.prixArticle IS NOT NULL")
    List<Article> findWithPrixNotNull();

//    @Query("SELECT DISTINCT a FROM Article a JOIN a.promotions p WHERE p.dateDebut <= :date AND (p.dateFin IS NULL OR p.dateFin >= :date)")
//    List<Article> findWithActivePromotions(@Param("date") LocalDate date);

    @Query("SELECT a FROM Article a WHERE LOWER(a.nomArticle) LIKE CONCAT('%', LOWER(:text), '%') AND a.prixArticle BETWEEN :min AND :max")
    List<Article> findByNomContainingAndPrixBetween(@Param("text") String text, @Param("min") float min, @Param("max") float max);
}





























//    //jebneha ml base sql
//    @Query(value = "SELECT a.* FROM articles a" +" JOIN articles_promotions ap ON a.id_article = ap.articles_id_article " +"JOIN promotions p ON ap.promotions_id_promotion = p.id_promotion"+" WHERE p.id_promotion=i;" ,nativeQuery=true)
//    List<Article> HETLIBELSQL(@Param("i") long id) ;

