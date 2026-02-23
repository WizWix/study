package sb.sbs.study.jpa.blog.message;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import sb.sbs.study.jpa.blog.entity.BlogArticle;

@NoArgsConstructor
@AllArgsConstructor
@Getter
public class ApiRequestAddArticle {
  private Long id;
  private String content;
  private String title;

  public BlogArticle toEntity() {
    return BlogArticle.builder().title(this.title).content(this.content).build();
  }
}
