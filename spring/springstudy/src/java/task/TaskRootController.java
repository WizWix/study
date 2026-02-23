package task;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class TaskRootController {
  private static final Logger LOGGER = LoggerFactory.getLogger(TaskRootController.class);

  @SuppressWarnings("SameReturnValue")
  @RequestMapping(value = "/task", method = RequestMethod.GET)
  public String index() {
    LOGGER.info("Accessing '/task'");
    return "task/index";
  }
}
