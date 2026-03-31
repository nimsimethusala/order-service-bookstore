package lk.ijse.bookstore.orderservice.service;

import lk.ijse.bookstore.orderservice.dto.OrderDTO;
import lk.ijse.bookstore.orderservice.entity.Order;

import java.util.List;

public interface OrderService {

    OrderDTO createOrder(OrderDTO orderDTO);

    OrderDTO getOrderById(String id);

    List<OrderDTO> getAllOrders();

    List<OrderDTO> getOrdersByCustomerEmail(String email);

    List<OrderDTO> getOrdersByStatus(Order.OrderStatus status);

    OrderDTO updateOrderStatus(String id, Order.OrderStatus status);

    void cancelOrder(String id);

    void deleteOrder(String id);
}
