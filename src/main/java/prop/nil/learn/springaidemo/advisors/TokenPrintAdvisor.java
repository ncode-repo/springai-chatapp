package prop.nil.learn.springaidemo.advisors;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.api.CallAdvisor;
import org.springframework.ai.chat.client.advisor.api.CallAdvisorChain;
import org.springframework.ai.chat.client.advisor.api.StreamAdvisor;
import org.springframework.ai.chat.client.advisor.api.StreamAdvisorChain;
import reactor.core.publisher.Flux;

@Slf4j
public class TokenPrintAdvisor implements CallAdvisor, StreamAdvisor {


  @Override
  public ChatClientResponse adviseCall(ChatClientRequest chatClientRequest,
      CallAdvisorChain callAdvisorChain) {
    log.info("TokenPrintAdvisor->adviseCall");
    log.info("Request: {}", chatClientRequest.prompt().getContents());
    ChatClientResponse chatClientResponse = callAdvisorChain.nextCall(chatClientRequest);
    log.info("TokenPrintAdvisor: Response received from the model");
    log.info("TokenPrintAdvisor: total token consumed:{}",
        chatClientResponse.chatResponse().getMetadata().getUsage().getTotalTokens());
    return chatClientResponse;
  }

  @Override
  public Flux<ChatClientResponse> adviseStream(ChatClientRequest chatClientRequest,
      StreamAdvisorChain streamAdvisorChain) {
    log.info("TokenPrintAdvisor->adviseStream");
    Flux<ChatClientResponse> chatClientResponseFlux= streamAdvisorChain.nextStream(chatClientRequest);
    return chatClientResponseFlux;
  }

  @Override
  public String getName() {
    return this.getClass().getName();
  }

  @Override
  public int getOrder() {
    return 0;
  }
}
