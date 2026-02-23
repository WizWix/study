package study.ch14_sic.command;

import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Getter
@Setter
public class Ch14_ListCommand {
  @DateTimeFormat(pattern = "yyyyMMddHH")
  private LocalDateTime from;
  @DateTimeFormat(pattern = "yyyyMMddHH")
  private LocalDateTime to;
}
