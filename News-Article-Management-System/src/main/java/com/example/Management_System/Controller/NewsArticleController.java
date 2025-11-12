package com.example.Management_System.Controller;

import com.example.Management_System.Api.ApiResponse;
import com.example.Management_System.Model.NewsArticle;
import com.example.Management_System.Service.NewsArticleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/news-article")
@RequiredArgsConstructor
public class NewsArticleController {

    private final NewsArticleService newsArticleService;

    @GetMapping("/get")
    public ResponseEntity<?> getNewsArticle() {
        return ResponseEntity.status(200).body(newsArticleService.getNewsArticles());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addNewsArticle(@RequestBody @Valid NewsArticle newsArticle, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        newsArticleService.addNewsArticle(newsArticle);
        return ResponseEntity.status(200).body(new ApiResponse("News article added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateNewsArticle(@PathVariable String id,@RequestBody @Valid NewsArticle newsArticle,Errors errors){
        if(errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        boolean isUpdated=newsArticleService.updateNewsArticle(id,newsArticle);
        if(isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("News article updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("News article not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteNewsArticle(@PathVariable String id){
        boolean isDeleted = newsArticleService.deleteNewsArticle(id);

        if(isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("News article deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("ID not found"));
    }

    @PutMapping("/publish/{id}")
    public ResponseEntity<?> publish(@PathVariable String id){
        boolean isPublished = newsArticleService.publishNewsArticle(id);
        if(isPublished){
            return ResponseEntity.status(200).body(new ApiResponse("News article has been published successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("News article id not found"));
    }

    @GetMapping("/published-article")
    public ResponseEntity<?> getPublished(){
        ArrayList<NewsArticle> published = newsArticleService.getPublished();
        if(published.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("there is no published news article"));
        }
        return ResponseEntity.status(200).body(published);
    }

    @GetMapping("/search-by-category/{category}")
    public ResponseEntity<?> searchByCategory(@PathVariable String category){
        ArrayList<NewsArticle> categoryList = newsArticleService.searchByCategory(category);
        if(categoryList.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("there is no news article with the given category"));
        }
        return ResponseEntity.status(200).body(categoryList);
    }

}
