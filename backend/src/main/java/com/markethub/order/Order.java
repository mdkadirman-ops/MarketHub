package com.markethub.order;
import jakarta.persistence.*;import java.math.BigDecimal;import java.time.Instant;
@Entity @Table(name="customer_orders")
public class Order {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;private String customerName;private String email;@Column(length=1000) private String address;private String status;private BigDecimal total;private Instant createdAt;
 protected Order(){} public Order(String n,String e,String a,BigDecimal t){customerName=n;email=e;address=a;total=t;status="PLACED";createdAt=Instant.now();}
 public Long getId(){return id;}public String getCustomerName(){return customerName;}public String getEmail(){return email;}public String getAddress(){return address;}public String getStatus(){return status;}public BigDecimal getTotal(){return total;}public Instant getCreatedAt(){return createdAt;}
}
