package prop.nil.learn.springaidemo.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import prop.nil.learn.springaidemo.helper.Helper;

@SpringBootTest
class ChatServiceImplTest {

  @Autowired
  private ChatService chatService;

  @Test
  void testSaveData() {
    System.out.println("testSaveData");
    chatService.saveData(Helper.getData());
    System.out.println("test Data saved.");
  }
}