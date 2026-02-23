package study.ch14_sic.controller;


import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.Setter;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import study.ch14_sic.command.Ch14_LoginCommand;
import study.ch14_sic.exception.Ch14_WrongIdPasswordException;
import study.ch14_sic.service.Ch14_AuthService;
import study.ch14_sic.session.Ch14_AuthInfo;

@Setter
@Controller
@RequestMapping("/study/14/login")
public class Ch14_LoginController {
  private Ch14_AuthService authService;

  public Ch14_LoginController(Ch14_AuthService authService) {
    this.authService = authService;
  }

  @GetMapping
  public String form(Model model, @CookieValue(value = "REMEMBER", required = false) Cookie rCookie) {
    Ch14_LoginCommand cmd = new Ch14_LoginCommand();
    if (rCookie != null) {
      cmd.setEmail(rCookie.getValue());
      cmd.setRememberEmail(true);
    }
    model.addAttribute("loginCommand", cmd);
    return "/study/14/login/loginForm";
  }

  @PostMapping
  public String submit(
      @ModelAttribute("loginCommand") Ch14_LoginCommand loginCommand,
      Errors errors,
      HttpSession session,
      HttpServletResponse response) {
    new Ch14_LoginCommand.LCValidator().validate(loginCommand, errors);
    if (errors.hasErrors()) {
      return "/study/14/login/loginForm";
    }
    try {
      Ch14_AuthInfo authInfo = authService.authenticate(loginCommand.getEmail(), loginCommand.getPassword());
      session.setAttribute("authInfo", authInfo);
      Cookie rememberCookie = new Cookie("REMEMBER", loginCommand.getEmail());
      rememberCookie.setPath("/");
      if (loginCommand.isRememberEmail()) rememberCookie.setMaxAge(60 * 60 * 24 * 30);
      else rememberCookie.setMaxAge(0);
      response.addCookie(rememberCookie);
      return "/study/14/login/loginSuccess";
    } catch (Ch14_WrongIdPasswordException e) {
      errors.reject("idPasswordNotMatching");
      return "/study/14/login/loginForm";
    }
  }
}
