package lk.ijse.bookstore.orderservice.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderItem {

    private Long bookId;

    private String bookTitle;

    private String bookAuthor;

    private String isbn;

    private Integer quantity;

    private BigDecimal unitPrice;

    private BigDecimal subtotal;
}
