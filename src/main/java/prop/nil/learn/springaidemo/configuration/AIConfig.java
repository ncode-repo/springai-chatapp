package prop.nil.learn.springaidemo.configuration;

import java.util.List;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.ChatMemoryRepository;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.ollama.api.OllamaOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AIConfig {

  @Bean
  public ChatMemory chatMemory() {
    ChatMemoryRepository repository = new InMemoryChatMemoryRepository();
    return MessageWindowChatMemory.builder().maxMessages(10).chatMemoryRepository(repository).build();
  }
  @Bean
  public ChatClient chatClient(ChatClient.Builder chatClientBuilder, ChatMemory chatMemory) {
    MessageChatMemoryAdvisor messageChatMemoryAdvisor = MessageChatMemoryAdvisor.builder(chatMemory)
        .build();
    return chatClientBuilder
//        .defaultAdvisors(new TokenPrintAdvisor(), new SimpleLoggerAdvisor(), new SafeGuardAdvisor(List.of("game")))
        .defaultAdvisors(messageChatMemoryAdvisor, new SimpleLoggerAdvisor(),new SafeGuardAdvisor(List.of("game")))
        .defaultOptions(OllamaOptions.builder()
            .model("codellama:latest")
            .temperature(0.3)
            .build())
        .build();
  }


//  @Bean
//  public ChatClient chatClient(ChatClient.Builder chatClientBuilder) {
//
//    return chatClientBuilder
//        .defaultOptions(OllamaOptions.builder()
//            .model("codellama:latest")
//            .temperature(0.3)
//            .build())
//        .build();
//  }


}
