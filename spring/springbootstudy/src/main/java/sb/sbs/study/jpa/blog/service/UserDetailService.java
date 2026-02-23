package sb.sbs.study.jpa.blog.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import sb.sbs.study.jpa.blog.repo.IBlogUserRepository;

@Service
@RequiredArgsConstructor
public class UserDetailService implements UserDetailsService {
  private final IBlogUserRepository repo;

  @Override
  public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
    return repo.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException(email));
  }
}
