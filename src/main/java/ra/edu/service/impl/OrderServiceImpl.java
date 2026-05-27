package ra.edu.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ra.edu.model.dto.request.OrderRequest;
import ra.edu.model.entity.Orders;
import ra.edu.model.entity.User;
import ra.edu.repository.OrderRepository;
import ra.edu.repository.UserRepository;
import ra.edu.service.OrderService;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements OrderService {
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    @Override
    public Orders createOrder(OrderRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> {

                    log.warn("{} - {} - {}",
                            "SYSTEM",
                            "Create Order",
                            "Không tìm thấy user");

                    return new RuntimeException("User không tồn tại");
                });

        Orders order = Orders.builder()
                .user(user)
                .totalAmount(request.getTotalAmount())
                .status("PENDING")
                .build();

        log.info("{} - {} - {}",
                "SYSTEM",
                "Create Order",
                "Tạo order thành công");

        return orderRepository.save(order);
    }
}