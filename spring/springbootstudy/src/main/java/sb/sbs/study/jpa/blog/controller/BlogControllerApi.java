package sb.sbs.study.jpa.blog.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sb.sbs.study.jpa.blog.entity.BlogArticle;
import sb.sbs.study.jpa.blog.message.ApiRequestAddArticle;
import sb.sbs.study.jpa.blog.message.ApiRequestUpdateArticle;
import sb.sbs.study.jpa.blog.message.ApiResponseArticle;
import sb.sbs.study.jpa.blog.service.BlogArticleService;

import java.util.List;

@RestController
@RequestMapping("/s/api/blog/article")
@RequiredArgsConstructor
public class BlogControllerApi {
  private final BlogArticleService service;

  @PostMapping
  public ResponseEntity<BlogArticle> addArticle(@RequestBody ApiRequestAddArticle article) {
    return new ResponseEntity<>(service.save(article), HttpStatus.CREATED);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteArticle(@PathVariable long id) {
    service.deleteById(id);
    return new ResponseEntity<>(HttpStatus.OK);
  }

  @GetMapping
  public ResponseEntity<List<ApiResponseArticle>> getAllArticles() {
    return new ResponseEntity<>(service.findAll().stream().map(ApiResponseArticle::new).toList(), HttpStatus.OK);
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponseArticle> getArticle(@PathVariable long id) {
    BlogArticle article = service.findById(id);
    return new ResponseEntity<>(article != null ? new ApiResponseArticle(service.findById(id)) : null, HttpStatus.OK);
  }

  @PutMapping("/{id}")
  public ResponseEntity<BlogArticle> updateArticle(@PathVariable long id, @RequestBody ApiRequestUpdateArticle article) {
    return new ResponseEntity<>(service.update(id, article), HttpStatus.OK);
  }
}
