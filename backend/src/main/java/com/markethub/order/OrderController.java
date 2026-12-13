package com.markethub.order;
import com.markethub.cart.*;import jakarta.validation.constraints.*;import jakarta.validation.Valid;import org.springframework.transaction.annotation.Transactional;import org.springframework.web.bind.annotation.*;import java.math.*;import java.util.*;
@RestController @RequestMapping("/api/v1/orders")
public class OrderController {
 private final OrderRepository orders;private final CartRepository carts;public OrderController(OrderRepository o,CartRepository c){orders=o;carts=c;}
 public record CreateOrder(@NotBlank String sessionId,@NotBlank String customerName,@Email @NotBlank String email,@NotBlank String address){}
 @PostMapping @Transactional public Order create(@Valid @RequestBody CreateOrder r){List<CartItem> items=carts.findBySessionId(r.sessionId());if(items.isEmpty())throw new IllegalArgumentException("Cart is empty");BigDecimal total=items.stream().map(i->i.getUnitPrice().multiply(BigDecimal.valueOf(i.getQuantity()))).reduce(BigDecimal.ZERO,BigDecimal::add);Order order=orders.save(new Order(r.customerName(),r.email(),r.address(),total));carts.deleteAll(items);return order;}
 @GetMapping public List<Order> byEmail(@RequestParam @Email String email){return orders.findByEmailIgnoreCaseOrderByCreatedAtDesc(email);}
 @GetMapping("/{id}") public Order get(@PathVariable Long id){return orders.findById(id).orElseThrow(()->new NoSuchElementException("Order not found"));}
}
