package study.ch13_sic.controller;

import lombok.Setter;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import study.ch13_sic.command.Ch13_RegisterRequest;
import study.ch13_sic.exception.Ch13_DuplicateMemberException;
import study.ch13_sic.service.Ch13_MemberRegisterService;

@Setter
@Controller
public class Ch13_RegisterController {
  private Ch13_MemberRegisterService memberRegisterService;

  public Ch13_RegisterController(Ch13_MemberRegisterService memberRegisterService) {
    this.memberRegisterService = memberRegisterService;
  }

  @RequestMapping("/study/13/register/step1")
  public String handleStep1() {
    return "/study/13/register/step1";
  }

  @PostMapping("/study/13/register/step2")
  public String handleStep2(@RequestParam(value = "agree", defaultValue = "false") Boolean agree, Model model) {
    if (!agree) return "/study/13/register/step1";
    model.addAttribute("registerRequest", new Ch13_RegisterRequest());
    return "/study/13/register/step2";
  }

  @GetMapping("/study/13/register/step2")
  public String handleStep2Get() {
    return "redirect:/study/13/register/step1";
  }

  @PostMapping("/study/13/register/step3")
  public String handleStep3(@ModelAttribute("registerRequest") Ch13_RegisterRequest regReq, Errors errors) {
    new Ch13_RegisterRequest.RRValidator().validate(regReq, errors);
    if (errors.hasErrors()) return "/study/13/register/step2";
    try {
      memberRegisterService.regist(regReq);
      return "/study/13/register/step3";
    } catch (Ch13_DuplicateMemberException ex) {
      errors.rejectValue("email", "duplicate");
      return "/study/13/register/step2";
    }
  }
}
