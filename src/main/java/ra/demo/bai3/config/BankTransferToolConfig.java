package ra.demo.bai3.config;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ra.demo.bai3.dto.TransferRequest;
import ra.demo.bai3.dto.TransferResponse;
import ra.demo.bai3.dto.TransferStatus;

import java.math.BigDecimal;
import java.util.UUID;
import java.util.function.Function;

@Configuration
@Slf4j
public class BankTransferToolConfig {
    private static final BigDecimal MOCK_BALANCE =
            new BigDecimal("5000000");

    @Bean
    public Function<TransferRequest, TransferResponse> bankTransferTool() {
        return request -> {

            log.info(
                    "[TOOL CALL] bankTransferTool: sender={}, receiver={}, bank={}, amount={}",
                    request.senderAccountId(),
                    request.receiverAccountNumber(),
                    request.bankCode(),
                    request.amount()
            );

            if (request.amount().compareTo(MOCK_BALANCE) > 0) {

                log.warn(
                        "[TOOL RESULT] FAILED - Insufficient balance"
                );

                return new TransferResponse(
                        null,
                        TransferStatus.FAILED,
                        "Số dư tài khoản không đủ"
                );
            }

            String transactionId =
                    "TX-" + UUID.randomUUID();

            log.info(
                    "[TOOL RESULT] SUCCESS - transactionId={}",
                    transactionId
            );

            return new TransferResponse(
                    transactionId,
                    TransferStatus.SUCCESS,
                    "Chuyển khoản thành công"
            );
        };
    }
}