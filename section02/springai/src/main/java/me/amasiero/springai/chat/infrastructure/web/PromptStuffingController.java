package me.amasiero.springai.chat.infrastructure.web;

import me.amasiero.springai.chat.port.PromptStuffingApi;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PromptStuffingController implements PromptStuffingApi {

    private final ChatClient chatClient;

    public PromptStuffingController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @Value("classpath:/promptTemplates/systemPromptTemplate.st")
    Resource systemPromptTemplate;

    @Override
    public String promptStuffing(String message) {
        return chatClient.prompt()
                .system(systemPromptTemplate)
                .user(message)
                .call()
                .content();
    }
}
