package study.ch13_sic.controller;


import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.Setter;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import study.ch13_sic.command.Ch13_LoginCommand;
import study.ch13_sic.exception.Ch13_WrongIdPasswordException;
import study.ch13_sic.service.Ch13_AuthService;
import study.ch13_sic.session.Ch13_AuthInfo;

@Setter
@Controller
@RequestMapping("/study/13/login")
public class Ch13_LoginController {
  private Ch13_AuthService authService;

  public Ch13_LoginController(Ch13_AuthService authService) {
    this.authService = authService;
  }

  @GetMapping
  public String form(Model model, @CookieValue(value = "REMEMBER", required = false) Cookie rCookie) {
    Ch13_LoginCommand cmd = new Ch13_LoginCommand();
    if (rCookie != null) {
      cmd.setEmail(rCookie.getValue());
      cmd.setRememberEmail(true);
    }
    model.addAttribute("loginCommand", cmd);
    return "/study/13/login/loginForm";
  }

  @PostMapping
  public String submit(
      @ModelAttribute("loginCommand") Ch13_LoginCommand loginCommand,
      Errors errors,
      HttpSession session,
      HttpServletResponse response) {
    new Ch13_LoginCommand.LCValidator().validate(loginCommand, errors);
    if (errors.hasErrors()) {
      return "/study/13/login/loginForm";
    }
    try {
      Ch13_AuthInfo authInfo = authService.authenticate(loginCommand.getEmail(), loginCommand.getPassword());
      session.setAttribute("authInfo", authInfo);
      Cookie rememberCookie = new Cookie("REMEMBER", loginCommand.getEmail());
      rememberCookie.setPath("/");
      if (loginCommand.isRememberEmail()) rememberCookie.setMaxAge(60 * 60 * 24 * 30);
      else rememberCookie.setMaxAge(0);
      response.addCookie(rememberCookie);
      return "/study/13/login/loginSuccess";
    } catch (Ch13_WrongIdPasswordException e) {
      errors.reject("idPasswordNotMatching");
      return "/study/13/login/loginForm";
    }
  }
}
