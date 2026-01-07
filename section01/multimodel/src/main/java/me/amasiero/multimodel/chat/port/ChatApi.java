package me.amasiero.multimodel.chat.port;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RequestMapping("/api")
public interface ChatApi {

    @GetMapping("/openai/chat")
    String openAIChat(@RequestParam("message") String message);

    @GetMapping("/ollama/chat")
    String ollamaChat(@RequestParam("message") String message);
}
