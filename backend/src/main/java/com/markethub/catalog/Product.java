package com.markethub.catalog;
import jakarta.persistence.*;import java.math.BigDecimal;
@Entity @Table(name="products")
public class Product {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name;
 @Column(nullable=false) private String category;
 @Column(nullable=false,precision=12,scale=2) private BigDecimal price;
 @Column(length=1200) private String description;
 private String emoji; private Double rating=4.5; private String tag="Featured"; private Integer stock=25; private boolean active=true;
 protected Product(){}
 public Product(String name,String category,BigDecimal price,String description,String emoji,Double rating,String tag,Integer stock){this.name=name;this.category=category;this.price=price;this.description=description;this.emoji=emoji;this.rating=rating;this.tag=tag;this.stock=stock;}
 public Long getId(){return id;} public String getName(){return name;} public String getCategory(){return category;} public BigDecimal getPrice(){return price;} public String getDescription(){return description;} public String getEmoji(){return emoji;} public Double getRating(){return rating;} public String getTag(){return tag;} public Integer getStock(){return stock;} public boolean isActive(){return active;}
 public void update(String name,String category,BigDecimal price,String description,String emoji,Integer stock){this.name=name;this.category=category;this.price=price;this.description=description;this.emoji=emoji;this.stock=stock;}
}
