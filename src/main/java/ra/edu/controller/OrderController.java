package ra.edu.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.model.dto.request.OrderRequest;
import ra.edu.model.dto.response.ApiDataResponse;
import ra.edu.model.entity.Orders;
import ra.edu.service.OrderService;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@Slf4j
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<ApiDataResponse<Orders>>
    createOrder(
            @Valid @RequestBody OrderRequest request
    ) {

        log.info("{} - {} - {}",
                "SYSTEM",
                "POST /api/orders",
                "Tạo order");

        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        true,
                        "Tạo order thành công",
                        orderService.createOrder(request),
                        null,
                        HttpStatus.CREATED
                ),

                HttpStatus.CREATED
        );
    }
}