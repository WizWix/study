package study;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class StudyRootController {
  private static final Logger LOGGER = LoggerFactory.getLogger(StudyRootController.class);

  @SuppressWarnings("SameReturnValue")
  @RequestMapping(value = "/study", method = RequestMethod.GET)
  public String index() {
    LOGGER.info("Accessing '/study'");
    return "study/index";
  }
}
