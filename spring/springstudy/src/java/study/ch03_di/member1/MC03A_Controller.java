package study.ch03_di.member1;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import study.ch03_di.member1.request.MC03A_RegisterRequest;
import study.ch03_di.member1.request.MC03A_UpdatePasswordRequest;

import java.time.LocalDateTime;

@Controller
public class MC03A_Controller {
  private static final Logger LOGGER = LoggerFactory.getLogger(MC03A_Controller.class);
  private final MC03A_DAO memberC03ADAO;

  public MC03A_Controller(@Qualifier("mc03a_dao") MC03A_DAO dao) {
    this.memberC03ADAO = dao;
  }

  @SuppressWarnings("SameReturnValue")
  @RequestMapping(value = {"/study/03/member1", "/study/03/member1/"}, method = RequestMethod.GET)
  public String index() {
    LOGGER.info("Accessing '/study/03/member1'");
    return "study/03/01/a/index";
  }

  @RequestMapping(value = "/study/03/member1/register", method = RequestMethod.POST, produces = "text/html;charset=UTF-8")
  @ResponseBody
  public String register(@ModelAttribute MC03A_RegisterRequest reg) {
    LOGGER.info("Accessing '/study/03/member1/register'");
    if (memberC03ADAO.selectByEmail(reg.getEmail()) != null) {
      return generateAlertResponse("등록 실패: 해당 이메일이 이미 존재합니다.");
    }
    MemberC03A m = new MemberC03A(reg.getEmail(), reg.getPassword(), reg.getName());
    m.setRegisterDateTime(LocalDateTime.now());
    memberC03ADAO.insert(m);
    return generateAlertResponse("등록 성공: '" + m.getEmail() + "'이 등록되었습니다.");
  }

  @RequestMapping(value = "/study/03/member1/update", method = RequestMethod.POST, produces = "text/html;charset=UTF-8")
  @ResponseBody
  public String update(@ModelAttribute MC03A_UpdatePasswordRequest upt) {
    LOGGER.info("Accessing '/study/03/member1/update'");
    MemberC03A m = memberC03ADAO.selectByEmail(upt.getEmail());

    if (m == null) return generateAlertResponse("갱신 실패: 해당하는 계정이 없습니다.");
    if (!m.getPassword().equals(upt.getOldPassword())) return generateAlertResponse("갱신 실패: 올바르지 않은 비밀번호입니다.");

    m.changePassword(upt.getOldPassword(), upt.getNewPassword());
    memberC03ADAO.update(m);
    return generateAlertResponse("갱신 성공: '" + m.getEmail() + "'이 갱신되었습니다.");
  }

  @RequestMapping(value = "/study/03/member1/list", method = RequestMethod.GET, produces = "text/html;charset=UTF-8")
  @ResponseBody
  public String list() {
    LOGGER.info("Accessing '/study/03/member1/list'");
    StringBuilder sb = new StringBuilder();
    sb.append("<!DOCTYPE html><html><head><title>멤버 목록</title></head><body><p>");
    for (MemberC03A m : memberC03ADAO.selectAll()) {
      sb.append(m.toString()).append("<br>");
    }
    sb.append("</p><a href='/study/03/member1'>메인으로 돌아가기</a></body></html>");
    return sb.toString();
  }

  private String generateAlertResponse(String message) {
    String m = "<!DOCTYPE html><html><head><title>Processing...</title></head><body><script>alert(\"%s\");window.location.href=\"/study/03/member1\";</script></body></html>";
    message = message.replace("\"", "\\\"").replace("\n", "\\n");
    return String.format(m, message);
  }
}
