package me.amasiero.springai.chat.infrastructure.advisor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.api.CallAdvisor;
import org.springframework.ai.chat.client.advisor.api.CallAdvisorChain;
import org.springframework.lang.NonNull;

public class TokenUsageAuditAdvisor implements CallAdvisor {

    private static final Logger LOGGER = LoggerFactory.getLogger(TokenUsageAuditAdvisor.class);

    @Override
    @NonNull
    public ChatClientResponse adviseCall(@NonNull ChatClientRequest chatClientRequest, @NonNull CallAdvisorChain callAdvisorChain) {
        var chatClientResponse = callAdvisorChain.nextCall(chatClientRequest);
        var chatResponse = chatClientResponse.chatResponse();
        if (chatResponse.getMetadata() != null) {
            var usage = chatResponse.getMetadata().getUsage();
            if (usage != null) {
                LOGGER.info("Token usage - Prompt: {}, Completion: {}, Total: {}",
                        usage.getPromptTokens(),
                        usage.getCompletionTokens(),
                        usage.getTotalTokens());
            }
        }
        return chatClientResponse;
    }

    @Override
    @NonNull
    public String getName() {
        return "TokenUsageAuditAdvisor";
    }

    @Override
    public int getOrder() {
        return 1;
    }
}
