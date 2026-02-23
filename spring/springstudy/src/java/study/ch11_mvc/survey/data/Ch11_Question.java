package study.ch11_mvc.survey.data;

import lombok.Getter;

import java.util.Collections;
import java.util.List;

@Getter
public class Ch11_Question {
  private final List<String> options;
  private final String question;

  public Ch11_Question(String question) {
    this(question, Collections.emptyList());
  }

  public Ch11_Question(String question, List<String> options) {
    this.question = question;
    this.options = options;
  }

  public boolean isChoice() {
    return options != null && !options.isEmpty();
  }
}
