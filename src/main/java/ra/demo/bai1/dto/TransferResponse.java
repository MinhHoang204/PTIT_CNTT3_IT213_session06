package ra.demo.bai1.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TransferResponse(
        @NotBlank(message = "transactionId không được để trống")
        String transactionId,

        @NotNull(message = "status không được null")
        TransferStatus status,

        @NotBlank(message = "message không được để trống")
        String message
) {
    public enum TransferStatus {
          SUCCESS,
          FAILED
    }
}