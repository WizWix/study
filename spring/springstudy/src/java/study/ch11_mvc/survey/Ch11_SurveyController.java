package study.ch11_mvc.survey;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import study.ch11_mvc.survey.data.Ch11_Answer;
import study.ch11_mvc.survey.data.Ch11_Question;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/study/11/survey")
public class Ch11_SurveyController {
  @GetMapping
  public String form(Model model) {
    List<Ch11_Question> qs = createQuestions();
    model.addAttribute("questions", qs);
    return "study/11/survey/form";
  }

  private List<Ch11_Question> createQuestions() {
    Ch11_Question q1 = new Ch11_Question("당신의 역할은 무엇입니까?", Arrays.asList("서버", "프론트", "풀스택"));
    Ch11_Question q2 = new Ch11_Question("가장 많이 사용하는 개발도구는 무엇입니까?", Arrays.asList("Eclipse IDE", "IntelliJ IDEA", "Sublime Text"));
    Ch11_Question q3 = new Ch11_Question("하고 싶은 말이 있나요?");
    return Arrays.asList(q1, q2, q3);
  }

  @PostMapping
  public String result(@ModelAttribute("answer") Ch11_Answer answer) {
    return "study/11/survey/result";
  }
}
