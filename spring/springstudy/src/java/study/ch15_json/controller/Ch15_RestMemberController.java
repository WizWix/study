package study.ch15_json.controller;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.Setter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import study.ch15_json.Ch15_Member;
import study.ch15_json.Ch15_MemberDao;
import study.ch15_json.command.Ch15_ChangePasswordCommand2;
import study.ch15_json.command.Ch15_RegisterRequest;
import study.ch15_json.exception.Ch15_DuplicateMemberException;
import study.ch15_json.service.Ch15_MemberRegisterService;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@SuppressWarnings({"SpringMvcPathVariableDeclarationInspection", "SpringJavaAutowiredFieldsWarningInspection"})
@Setter
@RestController
public class Ch15_RestMemberController {
  private final Logger log = LoggerFactory.getLogger(Ch15_RestMemberController.class);
  @Autowired
  private Ch15_MemberDao memberDao;
  @Autowired
  private Ch15_MemberRegisterService regsvc;
  @Autowired
  private Ch15_RegisterRequest.RRValidator rrValidator;

  @PostMapping(value = "/study/15/api/members/chanpw", consumes = "application/json")
  public void changePasswordJson(@RequestBody @Valid Ch15_ChangePasswordCommand2 cpc, HttpServletResponse resp) throws IOException {
    log.info(cpc.toString());
    Ch15_Member m = memberDao.selectByEmail(cpc.getEmail());
    if (m == null) {
      resp.sendError(HttpServletResponse.SC_NOT_FOUND);
      return;
    }
    if (!m.getPassword().equals(cpc.getCurrentPassword())) {
      resp.sendError(HttpServletResponse.SC_FORBIDDEN);
      return;
    }
    m.changePassword(cpc.getCurrentPassword(), cpc.getNewPassword());
    memberDao.update(m);
  }

  @InitBinder("ch15_RegisterRequest")
  protected void initBinder(WebDataBinder binder) {
    binder.addValidators(rrValidator);
  }

  @GetMapping("/study/15/api/l10")
  public List<Ch15_Member> l10() {
    log.info("l10 has been requested.");
    List<Ch15_Member> t = new ArrayList<>();
    for (int i = 1; i <= 10; i++) {
      var m = new Ch15_Member(String.format("email%d@email.com", i), "password" + i, "name" + i, LocalDateTime.now());
      m.setId((long) i);
      t.add(m);
    }
    return t;
  }

  @GetMapping("/study/15/api/m10")
  public Map<Long, Ch15_Member> m10() {
    log.info("m10 has been requested.");
    Map<Long, Ch15_Member> map = new HashMap<>();
    for (int i = 1; i <= 10; i++) {
      var m = new Ch15_Member(String.format("email%d@email.com", i), "password" + i, "name" + i, LocalDateTime.now());
      m.setId((long) i);
      map.put((long) i, m);
    }
    return map;
  }

  @GetMapping("/study/15/api/members/{id}")
  public Ch15_Member member(@PathVariable("id") long id, HttpServletResponse resp) throws IOException {
    Ch15_Member m = memberDao.selectById(id);
    if (m == null) {
      resp.sendError(HttpServletResponse.SC_NOT_FOUND);
      return null;
    }
    log.info("Member {} has been requested.", id);
    return m;
  }

  @GetMapping("/study/15/api/members")
  public List<Ch15_Member> members() {
    log.info("member list has been requested.");
    return memberDao.selectAll();
  }

  @GetMapping("/study/15/api/10")
  public List<Ch15_Member> members10() {
    log.info("member list (10) has been requested.");
    var full = memberDao.selectAll();
    int end = Math.min(full.size(), 10);
    return new ArrayList<>(full.subList(0, end));
  }

  @PostMapping("/study/15/api/members")
  public void newMember(@RequestBody @Valid Ch15_RegisterRequest rr, HttpServletResponse resp) throws IOException {
    try {
      long newMemberId = regsvc.regist(rr);
      resp.setHeader("Location", "/study/15/api/members/" + newMemberId);
      resp.setStatus(HttpServletResponse.SC_CREATED);
      log.info(rr.toString());
      log.info("[이메일={}][비밀번호={}] has been created", rr.getEmail(), rr.getPassword());
    } catch (Ch15_DuplicateMemberException e) {
      resp.sendError(HttpServletResponse.SC_CONFLICT);
    }
  }

  @GetMapping("/study/15/api/notice/{num}")
  public String notice(@PathVariable("num") long num) {
    log.info("Notice {}", num);
    return String.valueOf(num);
  }
}
