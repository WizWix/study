package sb.sbs.study.thymeleaf.board;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/s/board")
@RequiredArgsConstructor
public class BoardController {
  private final IBoardRepository boardRepo;

  @GetMapping
  String board(Model model) {
    model.addAttribute("boards", boardRepo.findAll());
    return "study/ch05/board";
  }
}
