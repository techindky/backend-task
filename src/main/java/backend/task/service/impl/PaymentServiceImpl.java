package backend.task.service.impl;

import backend.task.entity.PaymentEntity;
import backend.task.enums.PaymentStatus;
import backend.task.model.PaymentRequest;
import backend.task.model.PaymentResponse;
import backend.task.repository.PaymentRepository;
import backend.task.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;

    /** We can use scheduling to do the same task of updating the status of payment but since
     we have only 5sec interval and no other specific param, implementing scheduling may
     slow the application.
     **/
    private final ExecutorService executor = Executors.newCachedThreadPool();

    @Override
    public PaymentResponse initiatePayment(PaymentRequest paymentRequest) {
        PaymentEntity p = new PaymentEntity();
        p.setDealerId(paymentRequest.getDealerId());
        p.setAmount(paymentRequest.getAmount());
        p.setMethod(paymentRequest.getMethod());
        p.setStatus(PaymentStatus.PENDING);
        PaymentEntity payment = paymentRepository.save(p);

        executor.submit(() -> {
            try {
                Thread.sleep(5000L);
                payment.setStatus(PaymentStatus.SUCCESS);
                paymentRepository.save(payment);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                payment.setStatus(PaymentStatus.FAILED);
                paymentRepository.save(payment);
            }
        });

        return new PaymentResponse(payment);
    }
}

