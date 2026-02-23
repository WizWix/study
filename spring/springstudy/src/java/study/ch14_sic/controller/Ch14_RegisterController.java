package study.ch14_sic.controller;

import lombok.Setter;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import study.ch14_sic.command.Ch14_RegisterRequest;
import study.ch14_sic.exception.Ch14_DuplicateMemberException;
import study.ch14_sic.service.Ch14_MemberRegisterService;

@Setter
@Controller
public class Ch14_RegisterController {
  private Ch14_MemberRegisterService memberRegisterService;

  public Ch14_RegisterController(Ch14_MemberRegisterService memberRegisterService) {
    this.memberRegisterService = memberRegisterService;
  }

  @RequestMapping("/study/14/register/step1")
  public String handleStep1() {
    return "/study/14/register/step1";
  }

  @PostMapping("/study/14/register/step2")
  public String handleStep2(@RequestParam(value = "agree", defaultValue = "false") Boolean agree, Model model) {
    if (!agree) return "/study/14/register/step1";
    model.addAttribute("registerRequest", new Ch14_RegisterRequest());
    return "/study/14/register/step2";
  }

  @GetMapping("/study/14/register/step2")
  public String handleStep2Get() {
    return "redirect:/study/14/register/step1";
  }

  @PostMapping("/study/14/register/step3")
  public String handleStep3(@ModelAttribute("registerRequest") Ch14_RegisterRequest regReq, Errors errors) {
    new Ch14_RegisterRequest.RRValidator().validate(regReq, errors);
    if (errors.hasErrors()) return "/study/14/register/step2";
    try {
      memberRegisterService.regist(regReq);
      return "/study/14/register/step3";
    } catch (Ch14_DuplicateMemberException ex) {
      errors.rejectValue("email", "duplicate");
      return "/study/14/register/step2";
    }
  }
}
