package com.spring.ai.poc.config;

import java.util.Arrays;
import java.util.List;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatClientConfig {

  @Bean("testChat")
  public ChatClient chatClient(
      ChatClient.Builder builder, ToolCallbackProvider toolCallbackProvider) {
    for (ToolCallback callback : toolCallbackProvider.getToolCallbacks()) {
      System.out.println("Available MCP tool: " + callback.getToolDefinition());
    }

    Arrays.stream(toolCallbackProvider.getToolCallbacks())
        .forEach(tool -> System.out.println("MCP Tool: " + tool.getToolDefinition().name()));

    /*for (ToolCallback callback : toolCallbackProvider.getToolCallbacks()) {
        System.out.println(
                "MCP Tool: " +
                        callback.getToolDefinition().name()
        );
    }*/
    return builder
        .defaultAdvisors(List.of(new SimpleLoggerAdvisor()))
        .defaultTools(toolCallbackProvider)
        .build();
  }

  @Bean("promptChat")
  public ChatClient promptChat(ChatClient.Builder builder) {
    return builder.build();
  }
}
