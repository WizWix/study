package sb.sbs.study.jpa.member;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class MemberControllerTest {
  @Autowired
  protected MockMvc mock;
  @Autowired
  protected ObjectMapper objMapper;
  @Autowired
  IMemberRepository repo;
  @Autowired
  private WebApplicationContext context;

  @BeforeEach
  public void setupMock() {
    this.mock = MockMvcBuilders.webAppContextSetup(context).build();
    repo.deleteAll();
  }

  @Test
  @DisplayName("createMember: 사용자 추가")
  void testCreateMember() throws Exception {
    final String url = "/s/api/member";
    final String name = "사용자 이름 1";
    final String email = "test_email@email.com";
    final String nickname = "별명1";
    final LocalDate birthday = LocalDate.now();
    final String reqBody = objMapper.writeValueAsString(Member.builder().name(name).email(email).nickname(nickname).birthday(birthday).build());

    var result = mock.perform(post(url).contentType(MediaType.APPLICATION_JSON_VALUE).content(reqBody));
    result.andExpect(status().isCreated());
    List<Member> members = repo.findAll();
    assertThat(members.size()).isEqualTo(1);
    assertThat(members.getFirst().getName()).isEqualTo(name);
    assertThat(members.getFirst().getEmail()).isEqualTo(email);
    assertThat(members.getFirst().getNickname()).isEqualTo(nickname);
    assertThat(members.getFirst().getBirthday()).isEqualTo(birthday);
  }

  @Test
  @DisplayName("deleteMember: 사용자 제거")
  void testDeleteMember() throws Exception {
    final String url = "/s/api/member/{id}";
    final String name = "사용자 이름 1";
    final String email = "test_email@email.com";
    final String nickname = "별명1";
    final LocalDate birthday = LocalDate.now();
    var member = repo.save(Member.builder().name(name).email(email).nickname(nickname).birthday(birthday).build());

    mock.perform(delete(url, member.getId())).andExpect(status().isOk());

    List<Member> members = repo.findAll();
    assertThat(members).isEmpty();
  }

  @Test
  @DisplayName("getMemberById: 사용자 조회")
  void testGetMemberById() throws Exception {
    final String url = "/s/api/member/{id}";
    final String name = "사용자 이름 1";
    final String email = "test_email@email.com";
    final String nickname = "별명1";
    final LocalDate birthday = LocalDate.now();
    var member = repo.save(Member.builder().name(name).email(email).nickname(nickname).birthday(birthday).build());

    var result = mock.perform(get(url, member.getId()));
    result.andExpect(status().isOk())
        .andExpect(jsonPath("$.name").value(name))
        .andExpect(jsonPath("$.email").value(email))
        .andExpect(jsonPath("$.nickname").value(nickname))
        .andExpect(jsonPath("$.birthday").value(birthday.toString()));
  }

  @Test
  @DisplayName("getMembers: 사용자 목록 조회")
  void testGetMembers() throws Exception {
    final String url = "/s/api/member";
    final String name = "사용자 이름 1";
    final String email = "test_email@email.com";
    final String nickname = "별명1";
    final LocalDate birthday = LocalDate.now();
    repo.save(Member.builder().name(name).email(email).nickname(nickname).birthday(birthday).build());

    var result = mock.perform(get(url).accept(MediaType.APPLICATION_JSON));
    result.andExpect(status().isOk())
        .andExpect(jsonPath("$[0].name").value(name))
        .andExpect(jsonPath("$[0].email").value(email))
        .andExpect(jsonPath("$[0].nickname").value(nickname))
        .andExpect(jsonPath("$[0].birthday").value(birthday.toString()));
  }

//  @Test
//  @DisplayName("updateMember: 사용자 수정")
//  void testUpdateMember() throws Exception {
//    final String url = "/s/api/member";
//    final String name = "사용자 이름 1";
//    final String email = "test_email@email.com";
//    final String nickname = "별명1";
//    final LocalDate birthday = LocalDate.now();
//    var member = repo.save(Member.builder().name(name).email(email).nickname(nickname).birthday(birthday).build());
//
//    final String newName = "사용자 이름 11";
//    final String newEmail = "test_email2222@email.com";
//
//  }
}
