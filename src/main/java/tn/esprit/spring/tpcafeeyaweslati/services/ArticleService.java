package tn.esprit.spring.tpcafeeyaweslati.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.tpcafeeyaweslati.Entities.Article;
import tn.esprit.spring.tpcafeeyaweslati.repositories.ArticleRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class ArticleService implements IArticleService {
    private final ArticleRepository articleRepository;

    @Override
    public Article addArticle(Article article) {
        Article newArticle = articleRepository.save(article);
        return newArticle;
    }

    @Override
    public List<Article> saveArticles(List<Article> articles) {
        return articleRepository.saveAll(articles);
    }

    @Override
    public Article selectArticleByIdWithGet(Long id) {
        return articleRepository.findById(id).get();
    }

    @Override
    public Article selectArticleByIdWithOrElse(Long id) {
        Article articleTest = Article.builder()
                .idArticle(0L)
                .nomArticle("Article test")
                .prixArticle(0)
                .typeArticle(null)
                .build();

        return articleRepository.findById(id).orElse(articleTest);
    }

    @Override
    public List<Article> selectAllArticles() {
        return articleRepository.findAll();
    }

    @Override
    public void deleteArticle(Article article) {
        articleRepository.delete(article);
    }

    @Override
    public void deleteAllArticles() {
        articleRepository.deleteAll();
    }

    @Override
    public void deleteArticleById(Long id) {
        articleRepository.deleteById(id);
    }

    @Override
    public long countingArticles() {
        return articleRepository.count();
    }

    @Override
    public boolean verifArticleById(Long id) {
        return articleRepository.existsById(id);
    }

    @Override
    public Article ajouterArticleEtPromotions(Article article) {
        return null;
    }
}

