package com.example.Article.Controller;

import com.example.Article.Api.ApiResponse;
import com.example.Article.Model.Article;
import com.example.Article.Service.ArticleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/article")
@RequiredArgsConstructor
public class ArticleController {
    private final ArticleService articleService;

    //get All NewsArticles
    @GetMapping("/get")
    public ResponseEntity<?> getArticles() {
        ArrayList<Article> articles = articleService.getArticles();
        return ResponseEntity.status(200).body(articles);
    }

    //add a NewsArticle
    @PostMapping("/add")
    public ResponseEntity<?> addArticle(@RequestBody @Valid Article article, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        articleService.addArticle(article);
        return ResponseEntity.status(200).body(new ApiResponse("Article added successfuly.."));
    }

    //update a NewsArticle
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateArticle(@PathVariable String id, @RequestBody @Valid Article article, Errors errors) {

        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean isUpdated = articleService.ubdateArticle(id, article);
        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("article ubdated"));

        }
        return ResponseEntity.status(400).body(new ApiResponse("Article not found"));
    }

    //Delete a NewsArticle
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteArticle(@PathVariable String id) {
        boolean isDeleted = articleService.deleteArticle(id);
        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Article deleted"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Article not found"));
    }

    //Publish NewsArticles
    @PutMapping("/publish/{id}")
    public ResponseEntity<?> publishArticle(@PathVariable String id) {
        int result = articleService.publishArticle(id);
        if (result == 0) {
            return ResponseEntity.status(400).body(new ApiResponse("Article not found"));
        }
        if (result == 1) {
            return ResponseEntity.status(400).body(new ApiResponse("Article already published"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Article published"));
    }

    //Get all Published NewsArticles
    @GetMapping("/get/published")
    public ResponseEntity<?> getPublishedArticles() {
        return ResponseEntity.status(200).body(articleService.getArticles());
    }

    //Get NewsArticles by Category
    @GetMapping("/get/{category}")
    public ResponseEntity<?> getByCategory(@PathVariable String category) {
        return ResponseEntity.status(200).body(articleService.getByCaregory(category));
    }

}

