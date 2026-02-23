package study.ch11_mvc.member1;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import study.ch11_mvc.member1.request.MC11A_RegisterRequest;
import study.ch11_mvc.member1.service.MC11A_RegisterService;

@Controller
public class MC11A_Controller implements WebMvcConfigurer {
  private final MC11A_RegisterService regsvc;

  public MC11A_Controller(MC11A_RegisterService regsvc) {
    this.regsvc = regsvc;
  }

//  @RequestMapping(value = "/study/11/reg/error")
//  public String s00_error() {
//    return "study/11/reg/error";
//  }

  @Override
  public void addViewControllers(ViewControllerRegistry r) {
    r.addViewController("/study/11/reg/error").setViewName("study/11/reg/error");
  }

  @GetMapping("/study/11/reg")
  public String s01_index() {
    return "study/11/reg/index";
  }

  @PostMapping("/study/11/reg/tos")
  public String s02_tos() {
    return "study/11/reg/tos";
  }

  @PostMapping("/study/11/reg/input")
  public String s03_input(Model model, @RequestParam(name = "agree", required = false) boolean agree) {
    if (!agree) {
      model.addAttribute("reason", "약관에 동의해야 합니다.");
      return "redirect:study/11/reg/error";
    }
    model.addAttribute("rr", new MC11A_RegisterRequest());
    return "study/11/reg/input";
  }

  @PostMapping("/study/11/reg/done")
  public String s04_done(Model model, MC11A_RegisterRequest regreq) {
    if (!regreq.isPasswordEquals()) {
      model.addAttribute("reason", "비밀번호가 일치하지 않습니다.");
      return "redirect:study/11/reg/error";
    }
    regsvc.registerMember(regreq);
    model.addAttribute("name", regreq.getName());
    return "study/11/reg/done";
  }
}
