package com.spring.ai.poc.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/chat")
public class AiController extends BaseController {

  public AiController(@Qualifier("testChat") ChatClient chatClient) {
    super(chatClient);
  }

  /*private final ChatClient chatClient;

      public AiController(ChatClient chatClient) {
          this.chatClient = chatClient;
      }
  */

  @GetMapping()
  public String chat(@RequestParam String message) {

    /*    return chatClient.prompt()
    .user(message)
    .tools(mcpTools)
    .call()
    .content();*/

    return chatClient
        .prompt()
        .system(
            """
                You are an assistant with access to GitHub MCP tools.
                Always use the available GitHub MCP tools to answer GitHub questions and perform actions rather than giving generic steps or CLI instructions.
                If the user asks for their repositories without specifying a username or organization, call get_me first to find their GitHub login, then call search_repositories with query "user:<login>".
                """)
        .user(message)
        .call()
        .content();
  }
}
