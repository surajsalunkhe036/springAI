package com.spring.ai.poc.service;

import java.util.Map;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service
public class PromptStuffingService {

  private final ChatClient chatClientt;

  @Value("classpath:templates/prompts/prompt-stuffing.st")
  private Resource promptStuffing;

  public PromptStuffingService(@Qualifier("promptChat") ChatClient chatClient) {
    this.chatClientt = chatClient;
  }

  public String askThroughPromptStuffing(String document, String question) {
    return chatClientt
        .prompt()
        .system(
            """
                    You are a document question-answering assistant.
                    Answer questions using only the information
                    provided in the document.
                    If the answer is not present, say "I don't know".
                    Keep answers short and direct.
                    """)
        .user(
            """
                    Document:
                    %s

                    Question:
                    %s
                    """
                .formatted(document, question))
        .call()
        .content();
  }

  public String askThroughPromptStuffingFile(String document, String question) {

    PromptTemplate promptTemplate = new PromptTemplate(promptStuffing);

    return chatClientt
        .prompt(
            promptTemplate.create(
                Map.of(
                    "document", document,
                    "question", question)))
        .call()
        .content();
  }
}
