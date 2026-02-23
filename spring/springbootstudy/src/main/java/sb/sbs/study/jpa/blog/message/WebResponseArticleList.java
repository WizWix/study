package sb.sbs.study.jpa.blog.message;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class WebResponseArticleList {
  private final Long id;
  private final String content;
  private final String title;
}
