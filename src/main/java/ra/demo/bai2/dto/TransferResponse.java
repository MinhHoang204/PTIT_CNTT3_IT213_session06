package ra.demo.bai2.dto;

public record TransferResponse(
        String transactionId,
        TransferStatus status,
        String message
) {
}