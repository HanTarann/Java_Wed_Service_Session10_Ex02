package ra.edu.service;

import ra.edu.model.dto.request.PaymentRequest;

public interface PaymentService {
    void payment(PaymentRequest request);
}