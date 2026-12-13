package com.markethub.catalog;
import jakarta.validation.Valid;import org.springframework.data.domain.*;import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/api/v1")
public class ProductController {
 private final ProductRepository repo; public ProductController(ProductRepository repo){this.repo=repo;}
 @GetMapping("/products") public Page<Product> products(@RequestParam(defaultValue="") String q,@RequestParam(defaultValue="") String category,@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="12") int size){Pageable p=PageRequest.of(Math.max(0,page),Math.min(Math.max(1,size),100),Sort.by("id").descending());if(!category.isBlank())return repo.findByActiveTrueAndNameContainingIgnoreCaseOrActiveTrueAndCategoryContainingIgnoreCase(q,category,p);return repo.findAll(p);}
 @GetMapping("/products/{id}") public Product get(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new NoSuchElementException("Product not found"));}
 @GetMapping("/categories") public List<String> categories(){return repo.findAll().stream().map(Product::getCategory).distinct().sorted().toList();}
 @GetMapping("/admin/products") public List<Product> adminProducts(){return repo.findAll();}
 @PostMapping("/admin/products") public Product create(@Valid @RequestBody ProductRequest r){return repo.save(new Product(r.name(),r.category(),r.price(),r.description(),r.emoji(),4.5,"New",r.stock()==null?0:r.stock()));}
 @PutMapping("/admin/products/{id}") public Product update(@PathVariable Long id,@Valid @RequestBody ProductRequest r){Product p=get(id);p.update(r.name(),r.category(),r.price(),r.description(),r.emoji(),r.stock());return repo.save(p);}
 @DeleteMapping("/admin/products/{id}") public Map<String,String> delete(@PathVariable Long id){repo.delete(get(id));return Map.of("message","Product deleted");}
}
