package me.amasiero.multimodel.chat.infrastructure.web;

import me.amasiero.multimodel.chat.port.ChatApi;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController implements ChatApi {

    private final ChatClient openAiChatClient;
    private final ChatClient ollamaChatClient;


    public ChatController(
            @Qualifier("openAiChatClient") ChatClient openAiChatClient,
            @Qualifier("ollamaChatClient") ChatClient ollamaChatClient
    ) {
        this.openAiChatClient = openAiChatClient;
        this.ollamaChatClient = ollamaChatClient;
    }

    @Override
    public String openAIChat(String message) {
        return openAiChatClient.prompt(message).call().content();
    }

    @Override
    public String ollamaChat(String message) {
        return ollamaChatClient.prompt(message).call().content();
    }
}
