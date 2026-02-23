package sb.sbs.study.thymeleaf;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import sb.sbs.study.thymeleaf.fruit.Fruit;

import java.util.List;

@SuppressWarnings("SpringMvcPathVariableDeclarationInspection")
@Controller
@RequestMapping("/s")
public class MiscController {
  @GetMapping("/fruit")
  public String getFruit(Model model) {
    List<Fruit> fruits = List.of(new Fruit("apple"), new Fruit("banana"), new Fruit("kiwi"), new Fruit("orange"), new Fruit("watermelon"));
    model.addAttribute("fruits", fruits);
    return "study/ch05/fruit";
  }

  @GetMapping("/index")
  public String index() {
    return "study/ch05/index";
  }

  @GetMapping("/layout")
  String layout(Model model) {
    return "study/ch05/layout";
  }

  @GetMapping("/param")
  public String param(Model model, @RequestParam(value = "param1") String param1, @RequestParam(value = "param2") String param2) {
    model.addAttribute("param1", param1);
    model.addAttribute("param2", param2);
    return "study/ch05/param";
  }
}
