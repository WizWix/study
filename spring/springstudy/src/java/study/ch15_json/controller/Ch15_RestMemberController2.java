package study.ch15_json.controller;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import study.ch15_json.Ch15_Member;
import study.ch15_json.Ch15_MemberDao;
import study.ch15_json.command.Ch15_RegisterRequest;
import study.ch15_json.exception.Ch15_DuplicateMemberException;
import study.ch15_json.service.Ch15_MemberRegisterService;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("SpringMvcPathVariableDeclarationInspection")
@Setter
@Controller
public class Ch15_RestMemberController2 {
  private final Ch15_MemberDao memberDao;
  private final Ch15_MemberRegisterService regsvc;
  private final Ch15_RegisterRequest.RRValidator rrValidator;

  public Ch15_RestMemberController2(@Qualifier("Ch15_MemberDao") Ch15_MemberDao memberDao, @Qualifier("Ch15_MemberRegisterService") Ch15_MemberRegisterService regsvc, Ch15_RegisterRequest.RRValidator rrValidator) {
    this.memberDao = memberDao;
    this.regsvc = regsvc;
    this.rrValidator = rrValidator;
  }

  @InitBinder("ch15_RegisterRequest")
  protected void initBinder(WebDataBinder binder) {
    binder.addValidators(rrValidator);
  }

  @GetMapping("/study/15/api2/members/{id}")
  @ResponseBody
  public Ch15_Member member(@PathVariable("id") long id, HttpServletResponse resp) throws IOException {
    Ch15_Member m = memberDao.selectById(id);
    if (m == null) {
      resp.sendError(HttpServletResponse.SC_NOT_FOUND);
      return null;
    }
    return m;
  }

  @GetMapping("/study/15/api2/members")
  @ResponseBody
  public List<Ch15_Member> members() {
    return memberDao.selectAll();
  }

  @GetMapping("/study/15/api2/10")
  @ResponseBody
  public List<Ch15_Member> members10() {
    var full = memberDao.selectAll();
    int end = Math.min(full.size(), 10);
    return new ArrayList<>(full.subList(0, end));
  }

  @PostMapping("/study/15/api2/members")
  @ResponseBody
  public void newMember(@RequestBody @Valid Ch15_RegisterRequest rr, HttpServletResponse resp) throws IOException {
    try {
      long newMemberId = regsvc.regist(rr);
      resp.setHeader("Location", "/study/15/api2/members/" + newMemberId);
      resp.setStatus(HttpServletResponse.SC_CREATED);
    } catch (Ch15_DuplicateMemberException e) {
      resp.sendError(HttpServletResponse.SC_CONFLICT);
    }
  }
}
