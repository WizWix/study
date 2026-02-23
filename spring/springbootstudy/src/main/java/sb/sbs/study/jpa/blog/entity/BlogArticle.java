package sb.sbs.study.jpa.blog.entity;

import jakarta.annotation.Nonnull;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;

@Entity
@Table(name = "sc07_blog_article")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BlogArticle {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @Column
  @Nonnull
  private String title;
  @Column
  @Nonnull
  private String content;
  @Column
  @CreatedDate
  @Nonnull
  private LocalDateTime createdAt;
  @Column
  @LastModifiedDate
  @Nonnull
  private LocalDateTime updatedAt;

  @Builder
  public BlogArticle(@NonNull String title, @NonNull String content) {
    this.title = title;
    this.content = content;
  }

  public void update(String title, String content) {
    this.title = title;
    this.content = content;
  }
}
