package study.ch14_sic.controller;

import lombok.Setter;
import org.springframework.beans.TypeMismatchException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import study.ch14_sic.Ch14_Member;
import study.ch14_sic.Ch14_MemberDao;
import study.ch14_sic.exception.Ch14_MemberNotFoundException;

@Setter
@Controller
public class Ch14_DetailController {
  private Ch14_MemberDao memberDao;

  public Ch14_DetailController(Ch14_MemberDao memberDao) {
    this.memberDao = memberDao;
  }

  @GetMapping("/study/14/members/{id}")
  public String detail(@PathVariable("id") Long memId, Model model) {
    if (memId == 42) throw new ArithmeticException("Fourty-two");
    Ch14_Member member = memberDao.selectById(memId);
    if (member == null) throw new Ch14_MemberNotFoundException();
    model.addAttribute("member", member);
    return "/study/14/member/memberDetail";
  }

  @ExceptionHandler(Ch14_MemberNotFoundException.class)
  public String handleNotFoundException() {
    return "/study/14/member/noMember";
  }

  @ExceptionHandler(TypeMismatchException.class)
  public String handleTypeMismatchException() {
    return "/study/14/member/invalidId";
  }
}
