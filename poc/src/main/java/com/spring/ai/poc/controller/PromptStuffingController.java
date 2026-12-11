package com.spring.ai.poc.controller;

import com.spring.ai.poc.service.PromptStuffingService;
import java.util.Map;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/prompt-stuffing")
public class PromptStuffingController extends BaseController {

  @Autowired public PromptStuffingService promptStuffingService;

  public PromptStuffingController(@Qualifier("testChat") ChatClient chatClient) {
    super(chatClient);
  }

  @PostMapping()
  public String askThroughPromptStuffing(@RequestBody Map<String, String> request) {
    return promptStuffingService.askThroughPromptStuffing(
        request.get("document"), request.get("question"));
  }

  @PostMapping("/stfile")
  public String askThroughPromptStuffingSTFile(@RequestBody Map<String, String> request) {
    return promptStuffingService.askThroughPromptStuffingFile(
        request.get("document"), request.get("question"));
  }
}
