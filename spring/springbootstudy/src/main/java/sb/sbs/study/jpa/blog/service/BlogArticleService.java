package sb.sbs.study.jpa.blog.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import sb.sbs.study.jpa.blog.repo.IBlogArticleRepository;
import sb.sbs.study.jpa.blog.entity.BlogArticle;
import sb.sbs.study.jpa.blog.message.ApiRequestAddArticle;
import sb.sbs.study.jpa.blog.message.ApiRequestUpdateArticle;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class BlogArticleService {
  private final IBlogArticleRepository repo;

  public void deleteById(long id) {
    repo.deleteById(id);
  }

  public List<BlogArticle> findAll() {
    return repo.findAll();
  }

  public BlogArticle save(ApiRequestAddArticle req) {
    BlogArticle article = req.toEntity();
    return repo.save(article);
  }

  @Transactional
  public BlogArticle update(long id, ApiRequestUpdateArticle req) {
    BlogArticle article = findById(id);
    if (article != null) {
      article.update(req.getTitle(), req.getContent());
      repo.save(article);
      return article;
    }
    return null;
  }

  public BlogArticle findById(long id) {
    return repo.findById(id).orElse(null);
  }
}
