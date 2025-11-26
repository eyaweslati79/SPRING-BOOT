package tn.esprit.spring.tpcafeeyaweslati.RestController;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.tpcafeeyaweslati.Entities.Article;
import tn.esprit.spring.tpcafeeyaweslati.services.IArticleService;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("articles")
public class ArticleRestcontrollers {

    private final IArticleService articleService;

    @PostMapping
    public Article addArticle(@RequestBody Article a) {
        return articleService.addArticle(a);
    }

    @PostMapping("saveAll")
    public List<Article> addAllArticles(@RequestBody List<Article> articles) {
        return articleService.saveArticles(articles);
    }

    @GetMapping
    public List<Article> getAll() {
        return articleService.selectAllArticles();
    }

    @GetMapping("/{id}")
    public Article findByID(@PathVariable long id) {
        return articleService.selectArticleByIdWithGet(id);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable long id) {
        articleService.deleteArticleById(id);
    }

    @GetMapping("/count")
    public Long count() {
        return articleService.countingArticles();
    }

    @GetMapping("/exists/{id}")
    public boolean exists(@PathVariable long id) {
        return articleService.verifArticleById(id);
    }
}
