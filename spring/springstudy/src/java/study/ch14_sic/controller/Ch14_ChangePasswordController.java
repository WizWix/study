package study.ch14_sic.controller;

import jakarta.servlet.http.HttpSession;
import lombok.Setter;
import org.springframework.stereotype.Controller;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import study.ch14_sic.command.Ch14_ChangePasswordCommand;
import study.ch14_sic.exception.Ch14_WrongIdPasswordException;
import study.ch14_sic.service.Ch14_ChangePasswordService;
import study.ch14_sic.session.Ch14_AuthInfo;

@Setter
@Controller
@RequestMapping("/study/14/edit/changePassword")
public class Ch14_ChangePasswordController {
  private Ch14_ChangePasswordService changePasswordService;

  public Ch14_ChangePasswordController(Ch14_ChangePasswordService changePasswordService) {
    this.changePasswordService = changePasswordService;
  }

  @GetMapping
  public String form(@ModelAttribute("Ch14_ChangePasswordCommand") Ch14_ChangePasswordCommand pwdCmd) {
    return "/study/14/edit/changePwdForm";
  }

  @PostMapping
  public String submit(
      @ModelAttribute("Ch14_ChangePasswordCommand") Ch14_ChangePasswordCommand pwdCmd,
      Errors errors,
      HttpSession session) {
    new Ch14_ChangePasswordCommand.CPCValidator().validate(pwdCmd, errors);
    if (errors.hasErrors()) {
      return "/study/14/edit/changePwdForm";
    }
    Ch14_AuthInfo authInfo = (Ch14_AuthInfo) session.getAttribute("authInfo");
    try {
      changePasswordService.changePassword(authInfo.email(), pwdCmd.getCurrentPassword(), pwdCmd.getNewPassword());
      return "/study/14/edit/changedPwd";
    } catch (Ch14_WrongIdPasswordException e) {
      errors.rejectValue("currentPassword", "notMatching");
      return "/study/14/edit/changePwdForm";
    }
  }
}
