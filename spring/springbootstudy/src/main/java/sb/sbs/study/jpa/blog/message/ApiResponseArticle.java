package sb.sbs.study.jpa.blog.message;

import lombok.AllArgsConstructor;
import lombok.Getter;
import sb.sbs.study.jpa.blog.entity.BlogArticle;

@AllArgsConstructor
@Getter
public class ApiResponseArticle {
  private final String content;
  private final String title;

  public ApiResponseArticle(BlogArticle article) {
    this.title = article.getTitle();
    this.content = article.getContent();
  }
}
