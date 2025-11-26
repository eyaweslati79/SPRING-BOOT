package tn.esprit.spring.tpcafeeyaweslati.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.spring.tpcafeeyaweslati.Entities.Article;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Long> {
    //jebneha ml base sql
    @Query(value = "SELECT a.* FROM articles a" +" JOIN articles_promotions ap ON a.id_article = ap.articles_id_article " +"JOIN promotions p ON ap.promotions_id_promotion = p.id_promotion"+" WHERE p.id_promotion=i;" ,nativeQuery=true)
    List<Article> HETLIBELSQL(@Param("i") long id) ;
}
