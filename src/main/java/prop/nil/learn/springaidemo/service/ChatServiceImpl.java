package prop.nil.learn.springaidemo.service;

import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Slf4j
@Service
public class ChatServiceImpl implements ChatService {

  private final ChatClient chatClient;

  @Value("classpath:prompts/user-message.st")
  private Resource userMessage;
  @Value("classpath:prompts/system-message.st")
  private Resource systemMessage;

  private final VectorStore vectorStore;

  public ChatServiceImpl(ChatClient chatClient, VectorStore vectorStore) {
    this.chatClient = chatClient;
    this.vectorStore = vectorStore;
  }

  @Override
  public String chat(String userId, String query) {
    return chatClient.prompt()
        .advisors(advisorSpec -> advisorSpec.param(ChatMemory.CONVERSATION_ID, userId))
//        .system(system -> system.text(systemMessage))
        .user(user -> user.text(userMessage).param("concept", query))
        .call().content();
  }

  @Override
  public Flux<String> streamChat(String query) {
    return chatClient.prompt()
        .system(system -> system.text(systemMessage))
        .user(user -> user.text(userMessage).param("concept", query))
        .stream().content();
  }

//  @Override
//  public String chatTemplate() {
//    PromptTemplate strTemplate = PromptTemplate.builder()
//        .template("What is {techName}, tell me example of {exampleName}")
//        .build();
//    strTemplate.render(Map.of(
//        "techNmae", "Spring",
//          "exampleName", "Spring AI"
//    ));
//
//    return strTemplate.getTemplate();
//  }

  @Override
  public String chatTemplate(String userId, String query) {
//    SearchRequest  searchRequest = SearchRequest.builder()
//        .topK(3)
//        .similarityThreshold(0.7)
//        .query(query)
//        .build();
//    List<Document> documents = vectorStore.similaritySearch(searchRequest);
//    List<String> documentList = documents.stream().map(Document::getText).toList();
//    String contextData = String.join(", ", documentList);
//    log.info(contextData);


    return  this.chatClient
        .prompt()
//        .system(system-> system.text(systemMessage).param("documents", contextData))
        .advisors(QuestionAnswerAdvisor.builder(vectorStore)
            .searchRequest(SearchRequest.builder().topK(3).similarityThreshold(0.6).build())
            .build())
        .user(user->user.text(userMessage).param("query", query))
        .call().content();

  }

  @Override
  public void saveData(List<String> data) {
    List<Document> documentList = data.stream().map(Document::new).toList();
    vectorStore.add(documentList);
  }
}
