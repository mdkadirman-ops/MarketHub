package com.markethub.ai;
import com.markethub.catalog.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/v1/ai")
public class AiController{
 private final ProductRepository products;
 public AiController(ProductRepository p){
  products=p;
 }
 public record ChatRequest(String message){
 }
 public record ChatResponse(String reply,List<Product> recommendations){
 }
 @PostMapping("/chat")
 public ChatResponse chat(@RequestBody ChatRequest r){String q=Optional.ofNullable(r.message()).orElse("").toLowerCase();
  List<Product> all=products.findAll();List<Product> found=all.stream().filter(p->q.contains(p.getCategory().toLowerCase())||q.contains(p.getName().toLowerCase())).limit(4).toList();
 if(found.isEmpty()){java.util.regex.Matcher m=java.util.regex.Pattern.compile("(\\d{3,})").matcher(q);
  if(m.find()){java.math.BigDecimal budget=new java.math.BigDecimal(m.group(1));
   found=all.stream().filter(p->p.getPrice().compareTo(budget)<=0).limit(4).toList();
  }
 }
 if(found.isEmpty())found=all.stream().limit(3).toList();String reply="I searched the current MarketHub catalog. Here are some products to consider: "+found.stream().map(p->p.getName()+" (₹"+p.getPrice()+")").reduce((a,b)->a+", "+b).orElse("No matching products are listed yet.")+". You can tell me a category, budget or feature to narrow the results.";
 return new ChatResponse(reply,found);
 }
}
