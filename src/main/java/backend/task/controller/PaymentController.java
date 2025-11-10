package backend.task.controller;

import backend.task.model.PaymentRequest;
import backend.task.model.PaymentResponse;
import backend.task.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/payment")
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/initiate")
    public ResponseEntity<PaymentResponse> initiatePayment(@RequestBody PaymentRequest paymentRequest) {
        return ResponseEntity.ok(paymentService.initiatePayment(paymentRequest));
    }

    @GetMapping("/check-status/{paymentId}")
    public ResponseEntity<PaymentResponse> checkStatus(@PathVariable Long paymentId) {
        return ResponseEntity.ok(paymentService.checkStatus(paymentId));
    }
}
