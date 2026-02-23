package study.ch14_sic.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice("study.ch14_sic")
public class Ch14_CommonExceptionHandler {
  // This handles uncatched exception
  @ExceptionHandler(RuntimeException.class)
  public String handleRuntimeException(Model m, RuntimeException ex) {
    m.addAttribute("message", ex.getMessage());
    return "study/14/error/commonException";
  }
}
