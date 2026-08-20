package ra.demo.bai2.config;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.UUID;
import java.util.function.Function;

import vn.rikkeipay.dto.TransferRequest;
import vn.rikkeipay.dto.TransferResponse;
import vn.rikkeipay.dto.TransferStatus;

@Configuration
@Slf4j
public class BankTransferToolConfig {
    private static final BigDecimal MOCK_BALANCE =
            new BigDecimal("5000000");

    @Bean
    public Function<TransferRequest, TransferResponse> bankTransferTool() {
        return request -> {

            log.info(
                    "AI Tool [bankTransferTool] được gọi: sender={}, receiver={}, bank={}, amount={}",
                    request.senderAccountId(),
                    request.receiverAccountNumber(),
                    request.bankCode(),
                    request.amount()
            );

            // Kiểm tra số dư
            if (request.amount().compareTo(MOCK_BALANCE) > 0) {

                log.warn(
                        "Giao dịch FAILED: số dư không đủ. Balance={}, Amount={}",
                        MOCK_BALANCE,
                        request.amount()
                );

                return new TransferResponse(
                        "N/A",
                        TransferStatus.FAILED,
                        "Số dư tài khoản không đủ để thực hiện giao dịch"
                );
            }

            // Giả lập xử lý giao dịch thành công
            String transactionId =
                    "TX-" + UUID.randomUUID();

            log.info(
                    "Giao dịch SUCCESS: transactionId={}",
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