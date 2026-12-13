package com.markethub.cart;
import org.springframework.data.jpa.repository.JpaRepository;import java.util.*;
public interface CartRepository extends JpaRepository<CartItem,Long>{List<CartItem> findBySessionId(String sessionId);Optional<CartItem> findBySessionIdAndProductId(String sessionId,Long productId);void deleteByIdAndSessionId(Long id,String sessionId);}
