package study.ch12_msg_validate.member1;

import jakarta.validation.Valid;
import org.jspecify.annotations.Nullable;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.HandlerMapping;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import study.ch12_msg_validate.member1.request.MC12A_RegisterRequest;
import study.ch12_msg_validate.member1.service.MC12A_RegisterService;

import java.util.stream.Collectors;

@Controller
public class MC12A_Controller implements WebMvcConfigurer {
  private final MC12A_RegisterService regsvc;

  public MC12A_Controller(MC12A_RegisterService regsvc) {
    this.regsvc = regsvc;
  }

//  @RequestMapping(value = "/study/12/reg/error")
//  public String s00_error() {
//    return "study/12/reg/error";
//  }

  @Override
  public void addViewControllers(ViewControllerRegistry r) {
    r.addViewController("/study/12/reg/error").setViewName("study/12/reg/error");
  }

  @InitBinder
  protected void initBinder(WebDataBinder binder) {
    binder.setValidator(new MC12A_RegisterRequest.MC12A_RegisterRequestValidator());
  }

  @GetMapping("/study/12/reg")
  public String s01_index() {
    return "study/12/reg/index";
  }

  @PostMapping("/study/12/reg/tos")
  public String s02_tos() {
    return "study/12/reg/tos";
  }

  @PostMapping("/study/12/reg/input")
  public String s03_input(Model model, @RequestParam(name = "agree", required = false) boolean agree) {
    if (!agree) {
      model.addAttribute("reason", "약관에 동의해야 합니다.");
      return "redirect:/study/12/reg/error";
    }
    model.addAttribute("rr", new MC12A_RegisterRequest());
    return "study/12/reg/input";
  }

  @PostMapping("/study/12/reg/done")
  public String s04_done(Model model, @Valid MC12A_RegisterRequest regreq, Errors errors) {
//    if (!regreq.isPasswordEquals()) {
//      model.addAttribute("reason", "비밀번호가 일치하지 않습니다.");
//      return "redirect:study/12/reg/error";
//    }
    //new MC12A_RegisterRequest.MC12A_RegisterRequestValidator().validate(regreq, errors); // Can be skipped via @Valid annotation
    if (errors.hasErrors()) {
      String reason = errors.getAllErrors().stream().map(DefaultMessageSourceResolvable::getDefaultMessage).collect(Collectors.joining("\n"));
      System.out.println(reason);
      model.addAttribute("reason", reason);
      return "redirect:/study/12/reg/error";
    }
    regsvc.registerMember(regreq);
    model.addAttribute("name", regreq.getName());
    return "study/12/reg/done";
  }
}
