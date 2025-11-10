package backend.task.service;

import backend.task.model.PaymentRequest;
import backend.task.model.PaymentResponse;

public interface PaymentService {
    PaymentResponse initiatePayment(PaymentRequest paymentRequest);
}
