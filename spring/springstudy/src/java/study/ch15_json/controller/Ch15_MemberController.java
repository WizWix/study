package study.ch15_json.controller;

import jakarta.servlet.http.HttpServletResponse;
import lombok.Setter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import study.ch15_json.Ch15_Member;
import study.ch15_json.Ch15_MemberDao;
import study.ch15_json.command.Ch15_ChangePasswordCommand2;

import java.io.IOException;

@SuppressWarnings("SpringJavaAutowiredFieldsWarningInspection")
@Setter
@Controller
public class Ch15_MemberController {
  private final Logger log = LoggerFactory.getLogger(Ch15_MemberController.class);
  @Autowired
  private Ch15_MemberDao memberDao;

  // I always get 404 on this
//  @PostMapping(value = "/study/15/api/members/chanpw")
//  public void changePasswordForm(
//      @RequestParam("email") String email,
//      @RequestParam("currentPassword") String currentPassword,
//      @RequestParam("newPassword") String newPassword,
//      HttpServletResponse resp) throws IOException {
//    log.info("email: {}, currentPassword: {}, newPassword: {}", email, currentPassword, newPassword);
//    Ch15_Member m = memberDao.selectByEmail(email);
//    if (m == null) {
//      resp.sendError(HttpServletResponse.SC_NOT_FOUND);
//      return;
//    }
//    if (!m.getPassword().equals(currentPassword)) {
//      resp.sendError(HttpServletResponse.SC_FORBIDDEN);
//      return;
//    }
//    m.changePassword(currentPassword, newPassword);
//    memberDao.update(m);
//  }

  @GetMapping("/study/15/members/chanpw")
  public String chanpw(Model model) {
    model.addAttribute("ch15_ChangePasswordCommand2", new Ch15_ChangePasswordCommand2());
    return "/study/15/chanpw";
  }

  @PostMapping("/study/15/api/members/chanpw")
  public void changePasswordForm(
      @ModelAttribute Ch15_ChangePasswordCommand2 cpc,
      HttpServletResponse resp) throws IOException {
    log.info(cpc.toString());
    Ch15_Member m = memberDao.selectByEmail(cpc.getEmail());
    if (m == null) {
      resp.sendError(HttpServletResponse.SC_NOT_FOUND);
      return;
    }
    if (!m.getPassword().equals(cpc.getCurrentPassword())) {
      resp.sendError(HttpServletResponse.SC_FORBIDDEN);
      return;
    }
    m.changePassword(cpc.getCurrentPassword(), cpc.getNewPassword());
    memberDao.update(m);
  }
}
