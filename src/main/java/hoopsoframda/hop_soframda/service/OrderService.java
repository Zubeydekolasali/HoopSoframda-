package hoopsoframda.hop_soframda.service;

import hoopsoframda.hop_soframda.dto.OrderRequest;
import hoopsoframda.hop_soframda.entity.Order;
import hoopsoframda.hop_soframda.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order createOrder(OrderRequest request) {
        Order newOrder = new Order();
        newOrder.setCustomerAddress(request.getCustomerAddress());
        newOrder.setPaymentMethod(request.getPaymentMethod());
        newOrder.setTotalAmount(request.getTotalAmount());
        newOrder.setOrderSummary(request.getOrderSummary());

        return orderRepository.save(newOrder);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}