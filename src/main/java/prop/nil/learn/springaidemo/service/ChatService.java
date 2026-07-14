package prop.nil.learn.springaidemo.service;

import java.util.List;
import reactor.core.publisher.Flux;

public interface ChatService {

  String chat(String userId, String query);

  Flux<String> streamChat(String query);

//  ChatResponse chat(String query, Prompt prompt);

  String chatTemplate(String userId, String query);

  void saveData(List<String> data);
}
