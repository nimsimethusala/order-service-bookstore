package lk.ijse.bookstore.orderservice.controller;

import jakarta.validation.Valid;
import lk.ijse.bookstore.orderservice.dto.OrderDTO;
import lk.ijse.bookstore.orderservice.dto.ResponseDTO;
import lk.ijse.bookstore.orderservice.entity.Order;
import lk.ijse.bookstore.orderservice.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
//@CrossOrigin(origins = "*")
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<ResponseDTO<OrderDTO>> createOrder(@Valid @RequestBody OrderDTO orderDTO) {
        OrderDTO created = orderService.createOrder(orderDTO);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ResponseDTO<>(201, "Order created successfully", created));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseDTO<OrderDTO>> getOrderById(@PathVariable String id) {
        return ResponseEntity.ok(new ResponseDTO<>(200, "Order retrieved", orderService.getOrderById(id)));
    }

    @GetMapping
    public ResponseEntity<ResponseDTO<List<OrderDTO>>> getAllOrders() {
        return ResponseEntity.ok(new ResponseDTO<>(200, "Orders retrieved", orderService.getAllOrders()));
    }

    @GetMapping("/customer/{email}")
    public ResponseEntity<ResponseDTO<List<OrderDTO>>> getOrdersByEmail(@PathVariable String email) {
        return ResponseEntity.ok(new ResponseDTO<>(200, "Orders retrieved", orderService.getOrdersByCustomerEmail(email)));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<ResponseDTO<List<OrderDTO>>> getOrdersByStatus(@PathVariable Order.OrderStatus status) {
        return ResponseEntity.ok(new ResponseDTO<>(200, "Orders retrieved", orderService.getOrdersByStatus(status)));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ResponseDTO<OrderDTO>> updateStatus(@PathVariable String id,
                                                              @RequestParam Order.OrderStatus status) {
        return ResponseEntity.ok(new ResponseDTO<>(200, "Status updated", orderService.updateOrderStatus(id, status)));
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<ResponseDTO<Void>> cancelOrder(@PathVariable String id) {
        orderService.cancelOrder(id);
        return ResponseEntity.ok(new ResponseDTO<>(200, "Order cancelled", null));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseDTO<Void>> deleteOrder(@PathVariable String id) {
        orderService.deleteOrder(id);
        return ResponseEntity.ok(new ResponseDTO<>(200, "Order deleted", null));
    }

    @GetMapping("/health")
    public ResponseEntity<ResponseDTO<String>> health() {
        return ResponseEntity.ok(new ResponseDTO<>(200, "Order Service is running", "UP"));
    }
}
