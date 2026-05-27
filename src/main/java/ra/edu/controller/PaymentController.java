package ra.edu.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.model.dto.request.PaymentRequest;
import ra.edu.model.dto.response.ApiDataResponse;
import ra.edu.service.PaymentService;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
@Slf4j
public class PaymentController {
    private final PaymentService paymentService;

    @PostMapping("/pay")
    public ResponseEntity<ApiDataResponse<?>> payment(@Valid @RequestBody PaymentRequest request) {

        log.info("{} - {} - {}",
                "SYSTEM",
                "POST /api/payment/pay",
                "Bắt đầu thanh toán");

        paymentService.payment(request);

        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        true,
                        "Thanh toán thành công",
                        null,
                        null,
                        HttpStatus.OK
                ),

                HttpStatus.OK
        );
    }
}