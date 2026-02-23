package sb.sbs.study.sample;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(SampleBoardController.class)
@AutoConfigureMockMvc(addFilters = false)
public class C01ControllerTest {
  @Autowired
  private MockMvc mockMvc;

  @Test
  @DisplayName("Should return the full board list")
  void getBoardListTest() throws Exception {
    mockMvc.perform(get("/s/board_ex/list"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.length()").value(4)) // Check if 4 items are returned
        .andExpect(jsonPath("$[0].title").value("제목1"));
  }

  @Test
  @DisplayName("Should return 404 when ID does not exist")
  void getBoardNotFoundTest() throws Exception {
    mockMvc.perform(get("/s/board_ex").param("id", "99"))
        .andExpect(status().isNotFound());
  }

  @Test
  @DisplayName("Should return specific board when ID exists")
  void getBoardSuccessTest() throws Exception {
    mockMvc.perform(get("/s/board_ex").param("id", "1"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.seq").value(1))
        .andExpect(jsonPath("$.title").value("제목1"));
  }

  @Test
  @DisplayName("Should return 'Hello, world' by default")
  void helloDefaultTest() throws Exception {
    mockMvc.perform(get("/s/board_ex/hello")).andExpect(status().isOk()).andExpect(content().string("Hello, world"));
  }

  @Test
  @DisplayName("Should return custom greeting with name parameter")
  void helloWithNameTest() throws Exception {
    mockMvc.perform(get("/s/board_ex/hello").param("name", "JUnit")).andExpect(status().isOk()).andExpect(content().string("Hello, JUnit"));
  }
}
