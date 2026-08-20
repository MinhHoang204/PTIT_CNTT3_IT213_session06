package ra.demo.bai1.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
public record TransferRequest(
        @NotBlank(message = "senderAccountId không được để trống")
        String senderAccountId,

        @NotBlank(message = "receiverAccountNumber không được để trống")
        @Size(min = 6, max = 20, message = "Số tài khoản nhận phải có từ 6 đến 20 ký tự")
        String receiverAccountNumber,

        @NotBlank(message = "bankCode không được để trống")
        @Pattern(
                regexp = "VCB|TCB|MB|ACB|BIDV|VIB|VPB",
                message = "bankCode không hợp lệ. Chỉ chấp nhận: VCB, TCB, MB, ACB, BIDV, VIB, VPB"
        )
        String bankCode,

        @NotNull(message = "amount không được null")
        @DecimalMin(
                value = "10000.00",
                inclusive = false,
                message = "Số tiền chuyển phải lớn hơn 10.000 VND"
        )
        BigDecimal amount,
        @NotBlank(message = "description không được để trống")
        @Size(max = 255, message = "Nội dung chuyển khoản tối đa 255 ký tự")
        String description
) {
}
