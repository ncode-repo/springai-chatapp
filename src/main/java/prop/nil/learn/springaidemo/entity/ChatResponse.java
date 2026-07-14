package prop.nil.learn.springaidemo.entity;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ChatResponse {
  private String title;
  private String content;
  private String createYear;
}
