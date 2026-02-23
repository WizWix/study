package sb.sbs.study.thymeleaf.board;

import org.springframework.data.jpa.repository.JpaRepository;

public interface IBoardRepository extends JpaRepository<Board, Integer> {
  // blank
}
