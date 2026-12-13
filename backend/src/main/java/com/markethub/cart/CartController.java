package com.markethub.cart;
import com.markethub.catalog.*;import jakarta.validation.constraints.*;import jakarta.validation.Valid;import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/api/v1/cart")
public class CartController {
 private final CartRepository carts;private final ProductRepository products;public CartController(CartRepository c,ProductRepository p){carts=c;products=p;}
 public record AddRequest(@NotBlank String sessionId,@NotNull Long productId,@Min(1) @Max(20) int quantity){}
 public record UpdateRequest(@Min(1) @Max(20) int quantity){}
 @GetMapping public List<CartItem> get(@RequestParam String sessionId){return carts.findBySessionId(sessionId);}
 @PostMapping("/items") public CartItem add(@Valid @RequestBody AddRequest r){Product p=products.findById(r.productId()).orElseThrow(()->new NoSuchElementException("Product not found"));if(p.getStock()<r.quantity())throw new IllegalArgumentException("Insufficient stock");CartItem i=carts.findBySessionIdAndProductId(r.sessionId(),p.getId()).orElseGet(()->new CartItem(r.sessionId(),p.getId(),p.getName(),p.getCategory(),p.getEmoji(),p.getPrice(),0));i.setQuantity(i.getQuantity()+r.quantity());return carts.save(i);}
 @PatchMapping("/items/{id}") public CartItem update(@PathVariable Long id,@RequestBody UpdateRequest r){CartItem i=carts.findById(id).orElseThrow(()->new NoSuchElementException("Cart item not found"));i.setQuantity(r.quantity());return carts.save(i);}
 @DeleteMapping("/items/{id}") public Map<String,String> remove(@PathVariable Long id,@RequestParam String sessionId){carts.deleteByIdAndSessionId(id,sessionId);return Map.of("message","Item removed");}
}
