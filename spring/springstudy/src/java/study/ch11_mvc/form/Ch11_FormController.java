package study.ch11_mvc.form;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/study/11/form")
public class Ch11_FormController {
  @ModelAttribute("ch11_FormCommand")
  public Ch11_FormCommand createCommand() {
    return new Ch11_FormCommand();
  }

  @GetMapping
  public String form(Model model, Ch11_FormCommand fc) {
    fc.setLoginType("기업회원");
    List<String> loginTypes = new ArrayList<>();
    loginTypes.add("일반회원");
    loginTypes.add("기업회원");
    loginTypes.add("헤드헌터회원");
    model.addAttribute("loginTypes", loginTypes);

    List<Ch11_FormCode> jobCodes = Arrays.asList(
        new Ch11_FormCode("01", "프로그래머"),
        new Ch11_FormCode("02", "디자이너")
    );
    model.addAttribute("jobCodes", jobCodes);

    model.addAttribute("favoriteOsNames", new String[] {"윈도우 8", "윈도우 10", "윈도우 11", "우분투 25.04", "맥OS"});
    model.addAttribute("favoriteOsCodes", Arrays.asList(
        new Ch11_FormCode("01", "윈도우 8"),
        new Ch11_FormCode("02", "윈도우 10"),
        new Ch11_FormCode("03", "윈도우 11"),
        new Ch11_FormCode("04", "우분투 25.04"),
        new Ch11_FormCode("05", "맥OS")
    ));
    return "study/11/form/index";
  }

  @PostMapping
  public String result(@ModelAttribute("ch11_FormCommand") Ch11_FormCommand fc) {
    System.out.println("---- Submitted Form Data ----");
    System.out.println("Login Type: " + fc.getLoginType());
    System.out.println("Job Code: " + fc.getJobCode());
    System.out.println("Allow Noti: " + fc.isAllowNoti());
    if (fc.getFavoriteOsName() != null) System.out.println("Favorite OS Names: " + Arrays.toString(fc.getFavoriteOsName()));
    else System.out.println("Favorite OS Names: null");
    if (fc.getFavoriteOsCode() != null) System.out.println("Favorite OS Codes: " + Arrays.toString(fc.getFavoriteOsCode()));
    else System.out.println("Favorite OS Codes: null");
    System.out.println("------------------------------");
    return "redirect:/study/11/form";
  }
}
