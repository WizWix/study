package sb.sbs.study.jpa.blog.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import sb.sbs.study.jpa.blog.entity.BlogArticle;
import sb.sbs.study.jpa.blog.message.ApiRequestAddArticle;
import sb.sbs.study.jpa.blog.message.ApiResponseArticle;
import sb.sbs.study.jpa.blog.message.WebResponseArticleList;
import sb.sbs.study.jpa.blog.service.BlogArticleService;

import java.util.List;

@Controller
@RequestMapping("/s/blog")
@RequiredArgsConstructor
public class BlogControllerWeb {
  private final BlogArticleService service;

  @GetMapping("/{id}")
  public String getArticle(@PathVariable Long id, Model model) {
    BlogArticle article = service.findById(id);
    model.addAttribute("article", new ApiResponseArticle(article));
    model.addAttribute("id", id);
    return "study/ch07/view";
  }

  @GetMapping
  public String index(Model model) {
    List<WebResponseArticleList> articles = service.findAll().stream().map(a -> new WebResponseArticleList(a.getId(), a.getContent(), a.getTitle())).toList();
    model.addAttribute("articles", articles);
    return "study/ch07/index";
  }

  @GetMapping("/join")
  public String join() {
    return "study/ch07/join";
  }

  @GetMapping("/login")
  public String login(Model model) {
    return "study/ch07/login";
  }

  @GetMapping("/logout")
  public String logout() {
    return "study/ch07/logout";
  }

  @GetMapping("/new")
  public String newArticle(@RequestParam(required = false) Long id, Model model) {
    if (id == null) model.addAttribute("article", new ApiRequestAddArticle());
    else {
      BlogArticle article = service.findById(id);
      model.addAttribute("article", article);
    }
    return "study/ch07/new";
  }
}
