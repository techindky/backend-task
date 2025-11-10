package backend.task.model;

import backend.task.entity.PaymentEntity;
import backend.task.enums.PaymentMethod;
import backend.task.enums.PaymentStatus;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PaymentResponse {
    private Long paymentId;
    private Long dealerId;
    private Double amount;
    private PaymentMethod method;
    private PaymentStatus status;

    public PaymentResponse(PaymentEntity payment) {
        paymentId = payment.getId();
        dealerId = payment.getDealerId();
        amount = payment.getAmount();
        method = payment.getMethod();
        status = payment.getStatus();
    }
}
