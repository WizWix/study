package sb.sbs.study.jpa.blog.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import sb.sbs.study.jpa.blog.entity.BlogArticle;

public interface IBlogArticleRepository extends JpaRepository<BlogArticle, Long> {
  // blank
}
