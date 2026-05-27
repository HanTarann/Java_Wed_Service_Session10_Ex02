package ra.edu.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ra.edu.model.dto.request.PaymentRequest;
import ra.edu.model.entity.Orders;
import ra.edu.model.entity.UserAccount;
import ra.edu.repository.OrderRepository;
import ra.edu.repository.UserAccountRepository;
import ra.edu.service.PaymentService;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentServiceImpl implements PaymentService {

    private final OrderRepository orderRepository;
    private final UserAccountRepository accountRepository;

    @Override
    @Transactional
    public void payment(PaymentRequest request) {

        try {

            Orders order = orderRepository.findById(request.getOrderId())
                    .orElseThrow(() -> {

                        log.warn("{} - {} - {}",
                                "SYSTEM",
                                "Payment",
                                "Không tìm thấy order");

                        return new RuntimeException("Order không tồn tại");
                    });

            if (!order.getUser().getId().equals(request.getUserId())) {

                log.warn("{} - {} - {}",
                        "SYSTEM",
                        "Payment",
                        "Order không thuộc user");

                throw new RuntimeException("Order không thuộc user");
            }

            if (order.getStatus().equals("PAID")) {

                log.warn("{} - {} - {}",
                        "SYSTEM",
                        "Payment",
                        "Order đã thanh toán");

                throw new RuntimeException("Order đã thanh toán");
            }

            UserAccount account = accountRepository
                    .findByUserId(request.getUserId())
                    .orElseThrow(() -> {

                        log.warn("{} - {} - {}",
                                "SYSTEM",
                                "Payment",
                                "Không tìm thấy account");

                        return new RuntimeException("Account không tồn tại");
                    });

            if (account.getBalance() < request.getAmount()) {

                log.warn("{} - {} - {}",
                        "SYSTEM",
                        "Payment",
                        "Không đủ tiền");

                throw new RuntimeException("Không đủ tiền");
            }

            if (request.getAmount() == 9999) {

                throw new RuntimeException("Đứt kết nối DB");
            }

            account.setBalance(
                    account.getBalance() - request.getAmount()
            );

            order.setStatus("PAID");

            accountRepository.save(account);

            orderRepository.save(order);

            log.info("{} - {} - {}",
                    "SYSTEM",
                    "Payment",
                    "Thanh toán thành công");

        } catch (Exception e) {

            log.error("{} - {} - {}",
                    "SYSTEM",
                    "Payment",
                    "Lỗi hệ thống", e);

            throw e;
        }
    }
}