package com.example.articlerestapi.article;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ArticleServiceTest {

    @Mock
    private ArticleRepository repository;

    @InjectMocks
    private ArticleService articleService;

    // Test 1: Create an article
    @Test
    void shouldCreateArticle() {
        ArticleRequest request =
                new ArticleRequest("Java", "Learning Spring Boot");

        when(repository.save(any(Article.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Article result = articleService.create(request);

        assertNotNull(result);
        assertEquals("Java", result.getTitle());
        assertEquals("Learning Spring Boot", result.getContent());

        verify(repository, times(1)).save(any(Article.class));
    }

    // Test 2: Get all articles
    @Test
    void shouldReturnAllArticles() {
        Article article1 = new Article();
        article1.setTitle("Java");

        Article article2 = new Article();
        article2.setTitle("Python");

        when(repository.findAll())
                .thenReturn(List.of(article1, article2));

        List<Article> result = articleService.findAll();

        assertEquals(2, result.size());
        assertEquals("Java", result.get(0).getTitle());
        assertEquals("Python", result.get(1).getTitle());

        verify(repository).findAll();
    }

    // Test 3: Get article by ID
    @Test
    void shouldReturnArticleById() {
        Article article = new Article();
        article.setTitle("Java");

        when(repository.findById(1L))
                .thenReturn(Optional.of(article));

        Article result = articleService.findById(1L);

        assertNotNull(result);
        assertEquals("Java", result.getTitle());

        verify(repository).findById(1L);
    }

    // Test 4: Article does not exist
    @Test
    void shouldThrowExceptionWhenArticleNotFound() {
        when(repository.findById(100L))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {
            articleService.findById(100L);
        });

        verify(repository).findById(100L);
    }

    // Test 5: Delete an article
    @Test
    void shouldDeleteArticle() {
        Article article = new Article();
        article.setTitle("Java");

        when(repository.findById(1L))
                .thenReturn(Optional.of(article));

        articleService.delete(1L);

        verify(repository).findById(1L);
        verify(repository).delete(article);
    }
}