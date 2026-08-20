package ra.demo.bai3.dto;
import java.math.BigDecimal;

public record TransferRequest(
        String senderAccountId,
        String receiverAccountNumber,
        String bankCode,
        BigDecimal amount,
        String description
) {
}