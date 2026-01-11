package me.amasiero.springai.chat.port;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RequestMapping("/api")
public interface PromptStuffingApi {

    @GetMapping("/prompt-stuffing")
    String promptStuffing(@RequestParam("message") String message);
}
