package sb.sbs.study.jpa.blog.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import sb.sbs.study.jpa.blog.entity.BlogUser;
import sb.sbs.study.jpa.blog.repo.IBlogUserRepository;

@Service
@RequiredArgsConstructor
public class BlogUserService {
  private final PasswordEncoder encoder;
  private final IBlogUserRepository repo;

  public Long save(BlogUser user) {
    return repo.save(BlogUser.builder().email(user.getEmail()).password(encoder.encode(user.getPassword())).build()).getId();
  }
}
