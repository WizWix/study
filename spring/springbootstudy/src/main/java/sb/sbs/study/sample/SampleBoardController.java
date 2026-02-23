package sb.sbs.study.sample;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/s/board_ex")
public class SampleBoardController {
  private final List<BoardVO> sample = List.of(
      new BoardVO(1, "제목1", "테스터", "1번 내용입니다", LocalDateTime.now(), 10),
      new BoardVO(2, "제목2", "테스터", "2번 내용입니다", LocalDateTime.now(), 50),
      new BoardVO(3, "제목3", "테스터", "3번 내용입니다", LocalDateTime.now(), 100),
      new BoardVO(4, "제목4", "테스터", "4번 내용입니다", LocalDateTime.now(), 1500)
  );

  @GetMapping
  public ResponseEntity<BoardVO> getBoard(@RequestParam(value = "id", required = false) Integer id) {
    if (id == null) return ResponseEntity.notFound().build();
    return sample.stream().filter(b -> b.getSeq() == id).findFirst().map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
  }

  @GetMapping("/list")
  public List<BoardVO> getBoardList() {
    return sample;
  }

  @GetMapping("/hello")
  public String hello(@RequestParam(value = "name", defaultValue = "world") String name) {
    return "Hello, " + name;
  }
}
