package backend.task.model;

import backend.task.enums.PaymentMethod;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentRequest {
    private Long dealerId;
    private Double amount;
    private PaymentMethod method;
}
