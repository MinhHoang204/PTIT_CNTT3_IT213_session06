package ra.demo.bai4.controller;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/agent")
public class BankingAgentController {
    private final ChatClient chatClient;

    public BankingAgentController(
            ChatClient.Builder chatClientBuilder,
            MessageChatMemoryAdvisor memoryAdvisor) {

        this.chatClient = chatClientBuilder
                .defaultAdvisors(memoryAdvisor)
                .build();
    }

    private static final String SYSTEM_PROMPT = """
            Bạn là Banking AI Agent của RikkeiPay,
            đóng vai trò như một giao dịch viên ngân hàng
            cẩn trọng, chính xác và an toàn.

            Mỗi giao dịch bắt buộc phải có:

            - senderAccountId
            - receiverAccountNumber
            - bankCode
            - amount

            Nếu thiếu bất kỳ tham số nào:
            - Tuyệt đối không gọi bankTransferTool.
            - Không tự đoán thông tin.
            - Hỏi người dùng cung cấp thông tin còn thiếu.

            Chỉ gọi bankTransferTool khi tất cả tham số
            bắt buộc đã đầy đủ và hợp lệ.

            "100k" nghĩa là 100000 VND.
            "200k" nghĩa là 200000 VND.
            "1 triệu" nghĩa là 1000000 VND.

            Có thể chuyển:
            Vietcombank -> VCB
            Techcombank -> TCB
            MBBank -> MB
            BIDV -> BIDV
            ACB -> ACB

            Không được tuyên bố giao dịch thành công
            nếu chưa nhận được SUCCESS từ bankTransferTool.

            Trong mọi trường hợp, ưu tiên an toàn.
            Thà hỏi lại khách hàng còn hơn thực hiện
            giao dịch với thông tin không đầy đủ.
            """;

    @PostMapping("/chat")
    public Map<String, String> chat(
            @RequestParam String prompt,
            @RequestParam(defaultValue = "demo-user") String conversationId) {

        String response = chatClient
                .prompt()
                .system(SYSTEM_PROMPT)
                .user(prompt)
                .advisors(advisor -> advisor
                        .param(
                                MessageChatMemoryAdvisor.CHAT_MEMORY_CONVERSATION_ID_KEY,
                                conversationId
                        ))
                .tools("bankTransferTool")
                .call()
                .content();

        return Map.of(
                "conversationId", conversationId,
                "response", response
        );
    }
}