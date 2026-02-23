package sb.sbs.study.jpa.blog;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;
import sb.sbs.study.jpa.blog.entity.BlogArticle;
import sb.sbs.study.jpa.blog.message.ApiRequestAddArticle;
import sb.sbs.study.jpa.blog.message.ApiRequestUpdateArticle;
import sb.sbs.study.jpa.blog.repo.IBlogArticleRepository;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class BlogApiControllerTest {
  @Autowired
  protected MockMvc mock;
  @Autowired
  protected ObjectMapper objMapper;
  @Autowired
  IBlogArticleRepository repo;
  @Autowired
  private WebApplicationContext context;

  @Test
  @DisplayName("addArticle: 블로그 글 추가 성공")
  public void addArticle() throws Exception {
    final String url = "/s/api/blog/article";
    final String title = "글 제목";
    final String content = "글 내용";
    final ApiRequestAddArticle req = new ApiRequestAddArticle(content, title);
    final String reqBody = objMapper.writeValueAsString(req);

    var result = mock.perform(post(url).contentType(MediaType.APPLICATION_JSON_VALUE).content(reqBody));
    result.andExpect(status().isCreated());
    List<BlogArticle> articles = repo.findAll();
    assertThat(articles.size()).isEqualTo(1);
    assertThat(articles.getFirst().getTitle()).isEqualTo(title);
    assertThat(articles.getFirst().getContent()).isEqualTo(content);
  }

  @Test
  @DisplayName("deleteArticle: 글 삭제")
  public void deleteArticle() throws Exception {
    final String url = "/s/api/blog/article/{id}";
    final String title = "글 제목";
    final String content = "글 내용";
    BlogArticle article = repo.save(BlogArticle.builder().title(title).content(content).build());

    mock.perform(delete(url, article.getId())).andExpect(status().isOk());

    List<BlogArticle> articles = repo.findAll();
    assertThat(articles).isEmpty();
  }

  @Test
  @DisplayName("findAllArticles: 블로그 글 목록 조회")
  public void findAllArticles() throws Exception {
    final String url = "/s/api/blog/article";
    final String title = "글 제목";
    final String content = "글 내용";
    repo.save(BlogArticle.builder().title(title).content(content).build());

    var result = mock.perform(get(url).accept(MediaType.APPLICATION_JSON));
    result.andExpect(status().isOk()).andExpect(jsonPath("$[0].title").value(title)).andExpect(jsonPath("$[0].content").value(content));
  }

  @Test
  @DisplayName("findArticle: 글 조회")
  public void findArticle() throws Exception {
    final String url = "/s/api/blog/article/{id}";
    final String title = "글 제목";
    final String content = "글 내용";
    BlogArticle article = repo.save(BlogArticle.builder().title(title).content(content).build());

    var result = mock.perform(get(url, article.getId()));
    result.andExpect(status().isOk()).andExpect(jsonPath("$.title").value(title)).andExpect(jsonPath("$.content").value(content));
  }

  @BeforeEach
  public void setupMock() {
    this.mock = MockMvcBuilders.webAppContextSetup(context).build();
    repo.deleteAll();
  }

  @Test
  @DisplayName("updateArticle: 글 수정")
  public void updateArticle() throws Exception {
    final String url = "/s/api/blog/article/{id}";
    final String title = "글 제목";
    final String content = "글 내용";
    BlogArticle article = repo.save(BlogArticle.builder().title(title).content(content).build());

    final String newTitle = "새 글 제목";
    final String newContent = "새 글 내용";
    ApiRequestUpdateArticle req = new ApiRequestUpdateArticle(newTitle, newContent);

    var result = mock.perform(put(url, article.getId()).contentType(MediaType.APPLICATION_JSON_VALUE).content(objMapper.writeValueAsString(req)));
    result.andExpect(status().isOk());

    var article2 = repo.findById(article.getId());
    assertThat(article2.isPresent()).isTrue();
    assertThat(article2.get().getTitle()).isEqualTo(newTitle);
    assertThat(article2.get().getContent()).isEqualTo(newContent);
  }
}
