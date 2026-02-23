package sb.sbs.study.jpa.member;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.SimpleDateFormat;
import java.util.List;

@RestController
@RequestMapping("/s/api/member")
@RequiredArgsConstructor
public class MemberController {
  private final MemberService svc;

  @PostMapping
  public ResponseEntity<Member> createMember(@RequestBody Member member) {
    member = svc.createMember(member);
    return new ResponseEntity<>(member, HttpStatus.CREATED);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Long> deleteMember(@PathVariable Long id) {
    svc.deleteMember(id);
    return new ResponseEntity<>(id, HttpStatus.OK);
  }

  @GetMapping("/{id}")
  public ResponseEntity<Member> getMemberById(@PathVariable Long id) {
    return new ResponseEntity<>(svc.getMember(id).orElse(null), HttpStatus.OK);
  }

  @GetMapping
  public ResponseEntity<List<Member>> getMembers() {
    return new ResponseEntity<>(svc.getMembers(), HttpStatus.OK);
  }

  @PutMapping
  public ResponseEntity<Member> updateMember(@RequestBody Member member) {
    member = svc.updateMember(member);
    return new ResponseEntity<>(member, HttpStatus.OK);
  }
}
