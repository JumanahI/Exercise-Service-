package com.example.Management_System.Service;

import com.example.Management_System.Model.NewsArticle;
import org.springframework.stereotype.Service;

import java.util.ArrayList;


@Service
public class NewsArticleService {
    ArrayList<NewsArticle> newsArticles = new ArrayList<>();

    public ArrayList<NewsArticle> getNewsArticles() {
        return newsArticles;
    }

    public void addNewsArticle(NewsArticle newsArticle) {
        newsArticles.add(newsArticle);
    }

    public boolean updateNewsArticle(String id, NewsArticle newsArticle) {
        for (int i = 0; i < newsArticles.size(); i++) {
            if (newsArticles.get(i).getId().equals(id)) {
                newsArticles.set(i, newsArticle);
                return true;
            }
        }
        return false;
    }

    public boolean deleteNewsArticle(String id) {
        for (int i = 0; i < newsArticles.size(); i++) {
            if (newsArticles.get(i).getId().equalsIgnoreCase(id)) {
                newsArticles.remove(i);
                return true;
            }
        }
        return false;
    }

    public boolean publishNewsArticle(String id){
        for(NewsArticle newsArticle:newsArticles){
            if(newsArticle.getId().equalsIgnoreCase(id)){
                newsArticle.setPublished(true);
                return true;
            }
        }
        return false;
    }

    public ArrayList<NewsArticle> getPublished(){
        ArrayList<NewsArticle> published = new ArrayList<>();
        for (NewsArticle newsArticle:newsArticles){
            if(newsArticle.isPublished()){
                published.add(newsArticle);
            }
        }
        return published;
    }

    public ArrayList<NewsArticle> searchByCategory(String category){
        ArrayList<NewsArticle> categoryList =new ArrayList<>();
        for (NewsArticle newsArticle :newsArticles){
            if(newsArticle.getCategory().equalsIgnoreCase(category)){
                categoryList.add(newsArticle);
            }
        }
        return categoryList;
    }
}
