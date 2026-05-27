package ra.edu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.model.entity.Orders;

public interface OrderRepository extends JpaRepository<Orders, Long> {
}
