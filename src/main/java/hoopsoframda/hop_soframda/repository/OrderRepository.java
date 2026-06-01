package hoopsoframda.hop_soframda.repository;

import hoopsoframda.hop_soframda.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}