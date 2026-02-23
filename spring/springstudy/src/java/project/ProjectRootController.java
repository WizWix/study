package project;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class ProjectRootController {
  private static final Logger LOGGER = LoggerFactory.getLogger(ProjectRootController.class);

  @SuppressWarnings("SameReturnValue")
  @RequestMapping(value = "/proj", method = RequestMethod.GET)
  public String index() {
    LOGGER.info("Accessing '/proj'");
    return "proj/index";
  }
}
