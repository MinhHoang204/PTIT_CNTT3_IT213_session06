package ra.demo.bai3.controller;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/agent")
public class BankingAgentController {
    private final ChatClient chatClient;

    public BankingAgentController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder
                .defaultAdvisors(new SimpleLoggerAdvisor())
                .build();
    }

    @PostMapping("/chat")
    public Map<String, String> chat(@RequestParam String prompt) {
        String response = chatClient
                .prompt()
                .system("""
                        Bạn là trợ lý ngân hàng RikkeiPay.

                        Nhiệm vụ:
                        - Hỗ trợ khách hàng thực hiện giao dịch chuyển khoản.
                        - Khi người dùng yêu cầu chuyển khoản và cung cấp đầy đủ
                          thông tin, hãy sử dụng bankTransferTool.
                        - Không tự tạo transactionId.
                        - Không tự xác nhận giao dịch thành công nếu chưa nhận
                          được kết quả từ bankTransferTool.
                        - Số tiền được tính bằng VND.

                        Thông tin cần có:
                        1. senderAccountId
                        2. receiverAccountNumber
                        3. bankCode
                        4. amount
                        5. description
                        """)
                .user(prompt)
                .tools("bankTransferTool")
                .call()
                .content();

        return Map.of(
                "status", "success",
                "response", response
        );
    }
}