package study.ch11_mvc.survey.data;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Ch11_Answer {
  private List<String> responses;
  private Ch11_Responser p;
}
