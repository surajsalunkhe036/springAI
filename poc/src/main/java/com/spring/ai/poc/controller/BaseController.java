package com.spring.ai.poc.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai")
public class BaseController {

  public final ChatClient chatClient;

  public BaseController(@Qualifier("testChat") ChatClient chatClient) {
    this.chatClient = chatClient;
  }
}
