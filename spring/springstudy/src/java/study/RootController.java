package study;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.text.DateFormat;
import java.util.Date;
import java.util.Locale;

@Controller
public class RootController {
  private static final Logger LOGGER = LoggerFactory.getLogger(RootController.class);

  @SuppressWarnings("SameReturnValue")
  @RequestMapping(value = "/", method = RequestMethod.GET)
  public String index(Locale locale, Model model) {
    // Use {} instead of +, because + is much heavier operation
    LOGGER.info("Welcome home! The client's locale is {}", locale);
    DateFormat df = DateFormat.getDateTimeInstance(DateFormat.LONG, DateFormat.LONG, locale);
    String fd = df.format(new Date());
    // 2025년 12월 2일 오전 10시 10분 16초 KST
    model.addAttribute("serverTime", fd);
    return "index"; // This is what matters, not method name
  }
}
