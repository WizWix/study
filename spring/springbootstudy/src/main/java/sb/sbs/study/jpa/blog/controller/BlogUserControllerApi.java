package sb.sbs.study.jpa.blog.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sb.sbs.study.jpa.blog.entity.BlogUser;
import sb.sbs.study.jpa.blog.service.BlogUserService;

@RestController
@RequestMapping("/s/api/blog/user")
@RequiredArgsConstructor
public class BlogUserControllerApi {
  private final BlogUserService service;

  @PostMapping
  public ResponseEntity<Long> signUp(@RequestBody BlogUser user) {
    return new ResponseEntity<>(service.save(user), HttpStatus.CREATED);
  }
}
