package sb.sbs.study.security.samplewebsite;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.security.Principal;

@Controller
@RequestMapping("/security")
public class WebsiteController {
  @GetMapping
  public String home() {
    return "study/ch08/home";
  }

  @GetMapping("/login")
  public String login() {
    return "study/ch08/login";
  }

  @GetMapping("/access_denied")
  public String accessDenied() {
    return "study/ch08/access_denied";
  }

  @GetMapping("/member/info")
  public String memberInfo(Model model, @AuthenticationPrincipal SecurityMember member) {
    if (member != null) model.addAttribute("username", member.getUsername());
    return "study/ch08/member_info";
  }

  @GetMapping("/admin/dash")
  @ResponseBody
  public String adminDash() {
    return "Welcome admin!";
  }
}
