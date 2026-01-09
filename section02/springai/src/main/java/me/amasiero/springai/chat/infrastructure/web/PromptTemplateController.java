package me.amasiero.springai.chat.infrastructure.web;

import me.amasiero.springai.chat.port.PromptTemplateApi;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PromptTemplateController implements PromptTemplateApi {

    private final ChatClient chatClient;

    public PromptTemplateController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @Value("classpath:/promptTemplates/userPromptTemplate.st")
    Resource userPromptTemplate;

    @Override
    public String emailResponse(String customerName, String customerMessage) {
        var systemPrompt = """
                You are a professional customer service assistant which helps drafting email
                responses to improve the productivity of the customer support team
                """;

        return chatClient.prompt()
                .system(systemPrompt)
                .user(promptUserSpec -> promptUserSpec.text(userPromptTemplate)
                        .param("customerName", customerName)
                        .param("customerMessage", customerMessage))
                .call()
                .content();
    }
}
