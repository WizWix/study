package study.ch13_sic.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class Ch13_LogoutController {
  @RequestMapping("/study/13/logout")
  public String logout(HttpSession session) {
    session.invalidate();
    return "redirect:/study/13/main";
  }
}
