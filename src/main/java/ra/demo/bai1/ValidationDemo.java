package ra.demo.bai1;
import org.apache.el.util.Validation;
import ra.demo.bai1.dto.TransferRequest;

import javax.xml.validation.Validator;
import java.math.BigDecimal;

public class ValidationDemo {
    public static void main(String[] args) {
        TransferRequest request = new TransferRequest(
                "ACC-001",
                "",
                "XXX",
                new BigDecimal("10000"),
                "Test giao dịch không hợp lệ"
        );

        try (var factory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = factory.getValidator();
            Set<ConstraintViolation<TransferRequest>> violations = validator.validate(request);

            if (violations.isEmpty()) {
                System.out.println("[ALLOWED] Request hợp lệ.");
            } else {
                System.out.println("[BLOCKED] Request bị Validation chặn:");
                violations.forEach(v -> System.out.println(
                        " - field=" + v.getPropertyPath()
                                + ", message=" + v.getMessage()
                ));
            }
        }
    }
}