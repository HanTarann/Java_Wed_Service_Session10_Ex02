package ra.edu.service;

import ra.edu.model.dto.request.OrderRequest;
import ra.edu.model.entity.Orders;

public interface OrderService {
    Orders createOrder(OrderRequest request);
}