package ra.demo.bai2.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class BankingAiService {
    private final ChatClient chatClient;

    public BankingAiService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String process(String userMessage) {

        return chatClient.prompt()
                .user(userMessage)
                .tools("bankTransferTool")
                .call()
                .content();
    }
}