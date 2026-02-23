package study.ch14_sic.controller;


import lombok.Setter;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import study.ch14_sic.Ch14_Member;
import study.ch14_sic.Ch14_MemberDao;
import study.ch14_sic.command.Ch14_ListCommand;

import java.util.List;

@Setter
@Controller
public class Ch14_ListController {
  private final Ch14_MemberDao dao;

  public Ch14_ListController(Ch14_MemberDao dao) {
    this.dao = dao;
  }

  @RequestMapping("/study/14/members")
  public String list(@ModelAttribute("cmd") Ch14_ListCommand cmd, Errors errs, Model model) {
    if (errs.hasErrors()) {
      return "/study/14/member/memberList";
    }
    if (cmd.getFrom() != null && cmd.getTo() != null) {
      List<Ch14_Member> members = dao.selectByRegdate(cmd.getFrom(), cmd.getTo());
      model.addAttribute("members", members);
    }
    return "/study/14/member/memberList";
  }
}
