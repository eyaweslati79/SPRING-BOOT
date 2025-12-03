package tn.esprit.spring.tpcafeeyaweslati.services;

import tn.esprit.spring.tpcafeeyaweslati.Entities.Article;
import java.util.List;

public interface IArticleService {
    Article addArticle(Article article);
    List<Article> saveArticles(List<Article> articles);
    Article selectArticleByIdWithGet(Long id);
    Article selectArticleByIdWithOrElse(Long id);
    List<Article> selectAllArticles();
    void deleteArticle(Article article);
    void deleteAllArticles();
    void deleteArticleById(Long id);
    long countingArticles();
    boolean verifArticleById(Long id);
    Article ajouterArticleEtPromotions(Article article);

}
