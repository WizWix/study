package sb.sbs.study.jpa.blog.message;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Getter
public class ApiRequestUpdateArticle {
  private String title;
  private String content;
}
