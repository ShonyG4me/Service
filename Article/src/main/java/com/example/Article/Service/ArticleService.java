package com.example.Article.Service;

import com.example.Article.Model.Article;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.ArrayList;

@Service
public class ArticleService {
    ArrayList<Article> articles = new ArrayList<>();

    //get All NewsArticles
    public ArrayList<Article> getArticles() {
        return articles;
    }

    //add a NewsArticle
    public void addArticle(Article article) {
        articles.add(article);
    }

    //update a NewsArticle
    public boolean ubdateArticle(String id, Article article) {
        for (int i = 0; i < articles.size(); i++) {
            if (articles.get(i).getId().equalsIgnoreCase(id)) {
                articles.set(i, article);
                return true;
            }
        }
        return false;
    }

    //Delete a NewsArticle
    public boolean deleteArticle(String id) {
        for (int i = 0; i < articles.size(); i++) {
            if (articles.get(i).getId().equalsIgnoreCase(id)) {
                articles.remove(i);
                return true;
            }
        }
        return false;
    }

    //Publish NewsArticles
    public int publishArticle(String id) {
        for (Article article : articles) {
            if (article.getId().equalsIgnoreCase(id)) {
                if (article.isPulished()) {
                    return 1;
                }
                article.setPulished(true);
                article.setPublishDate(LocalDate.now());
                return 2;
            }
        }
        return 0;
    }

    //Get all Published NewsArticles
    public ArrayList<Article> getPublishedArticles() {
        ArrayList<Article> result = new ArrayList<>();
        for (Article article : articles) {
            if (article.isPulished()) {
                result.add(article);
            }
        }
        return result;
    }

    //Get NewsArticles by Category
    public ArrayList<Article> getByCaregory(String category) {
        ArrayList<Article> result = new ArrayList<>();
        for (Article article : articles) {
            if (article.getCategory().equalsIgnoreCase(category)) {
                result.add(article);
            }
        }
        return result;
    }
}
