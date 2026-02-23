package study.ch09_mvc;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

// No need to declare 'HelloConfig' because 'WebConfig' already handles that
// Just handle all of those stuff in 'WebConfig'
@Controller
public class Ch09_HelloController {
  @GetMapping("/study/09/hello")
  public String hello(Model model, @RequestParam(value = "name", required = false, defaultValue = "NULL") String name) {
    model.addAttribute("greeting", "안녕하세요, " + name);
    return "study/09/hello";
  }
}
