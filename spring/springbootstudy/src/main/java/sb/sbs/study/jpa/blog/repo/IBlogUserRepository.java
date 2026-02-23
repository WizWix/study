package sb.sbs.study.jpa.blog.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import sb.sbs.study.jpa.blog.entity.BlogUser;

import java.util.Optional;

public interface IBlogUserRepository extends JpaRepository<BlogUser, Long> {
  Optional<BlogUser> findByEmail(String username);
}
