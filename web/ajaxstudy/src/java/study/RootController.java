package study;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller()
public class RootController {
  @GetMapping("/ajax/demo")
  public String aJaxDemo() {
    return "ajax/ajax_demo";
  }

  @GetMapping("/jquery/demo")
  public String jQueryAjaxDemo() {
    return "jquery/jquery_ajax_demo";
  }

  @GetMapping("/")
  public String root() {
    return "home";
  }
}
