package study.ch14_sic.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class Ch14_LogoutController {
  @RequestMapping("/study/14/logout")
  public String logout(HttpSession session) {
    session.invalidate();
    return "redirect:/study/14/main";
  }
}
