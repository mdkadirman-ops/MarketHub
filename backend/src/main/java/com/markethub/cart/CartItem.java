package com.markethub.cart;
import jakarta.persistence.*;import java.math.BigDecimal;
@Entity @Table(name="cart_items")
public class CartItem {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; private String sessionId; private Long productId; private String productName; private String category; private String emoji; private BigDecimal unitPrice; private Integer quantity;
 protected CartItem(){} public CartItem(String s,Long p,String n,String c,String e,BigDecimal price,Integer q){sessionId=s;productId=p;productName=n;category=c;emoji=e;unitPrice=price;quantity=q;}
 public Long getId(){return id;} public String getSessionId(){return sessionId;} public Long getProductId(){return productId;} public String getProductName(){return productName;} public String getCategory(){return category;} public String getEmoji(){return emoji;} public BigDecimal getUnitPrice(){return unitPrice;} public Integer getQuantity(){return quantity;} public void setQuantity(Integer q){quantity=q;}
}
