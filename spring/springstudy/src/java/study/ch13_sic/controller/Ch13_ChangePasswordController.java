package study.ch13_sic.controller;

import jakarta.servlet.http.HttpSession;
import lombok.Setter;
import org.springframework.stereotype.Controller;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import study.ch13_sic.command.Ch13_ChangePasswordCommand;
import study.ch13_sic.exception.Ch13_WrongIdPasswordException;
import study.ch13_sic.service.Ch13_ChangePasswordService;
import study.ch13_sic.session.Ch13_AuthInfo;

@Setter
@Controller
@RequestMapping("/study/13/edit/changePassword")
public class Ch13_ChangePasswordController {
  private Ch13_ChangePasswordService changePasswordService;

  public Ch13_ChangePasswordController(Ch13_ChangePasswordService changePasswordService) {
    this.changePasswordService = changePasswordService;
  }

  @GetMapping
  public String form(@ModelAttribute("Ch13_ChangePasswordCommand") Ch13_ChangePasswordCommand pwdCmd) {
    return "/study/13/edit/changePwdForm";
  }

  @PostMapping
  public String submit(
      @ModelAttribute("Ch13_ChangePasswordCommand") Ch13_ChangePasswordCommand pwdCmd,
      Errors errors,
      HttpSession session) {
    new Ch13_ChangePasswordCommand.CPCValidator().validate(pwdCmd, errors);
    if (errors.hasErrors()) {
      return "/study/13/edit/changePwdForm";
    }
    Ch13_AuthInfo authInfo = (Ch13_AuthInfo) session.getAttribute("authInfo");
    try {
      changePasswordService.changePassword(authInfo.email(), pwdCmd.getCurrentPassword(), pwdCmd.getNewPassword());
      return "/study/13/edit/changedPwd";
    } catch (Ch13_WrongIdPasswordException e) {
      errors.rejectValue("currentPassword", "notMatching");
      return "/study/13/edit/changePwdForm";
    }
  }
}
