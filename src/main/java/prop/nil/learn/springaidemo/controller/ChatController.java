package prop.nil.learn.springaidemo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import prop.nil.learn.springaidemo.entity.ChatResponse;
import prop.nil.learn.springaidemo.service.ChatService;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/")
public class ChatController {

  private final ChatService chatService;

  public ChatController(ChatService chatService) {
    this.chatService = chatService;
  }

  @GetMapping("/chat")
  public ResponseEntity<String> chat(@RequestParam(value = "q") String query,
  @RequestHeader("userId") String userId) {

    return ResponseEntity.ok(chatService.chat(userId, query));

  }

  @GetMapping("/chat_rag")
  public ResponseEntity<String> chat2(@RequestParam(value = "q") String query,
      @RequestHeader("userId") String userId) {

    return ResponseEntity.ok(chatService.chatTemplate(userId, query));

  }


  @GetMapping("/stream-chat")
  public Flux<String> streamChat(@RequestParam(value = "q") String query) {
    return chatService.streamChat(query);
  }
}
