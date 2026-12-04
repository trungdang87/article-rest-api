package com.example.articlerestapi.article;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ArticleService {

    private final ArticleRepository repository;

    public ArticleService(ArticleRepository repository) {
        this.repository = repository;
    }

    public Article create(ArticleRequest request) {
        Article article = new Article(request.title(), request.content());
        return repository.save(article);
    }

    public List<Article> findAll() {
        return repository.findAll();
    }

    public Article findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Article not found: " + id));
    }

    public Article update(Long id, ArticleRequest request) {
        Article article = findById(id);
        article.update(request.title(), request.content());
        return repository.save(article);
    }

    public void delete(Long id) {
        Article article = findById(id);
        repository.delete(article);
    }
}
