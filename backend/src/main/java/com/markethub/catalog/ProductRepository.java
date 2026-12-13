package com.markethub.catalog;
import org.springframework.data.domain.*;import org.springframework.data.jpa.repository.JpaRepository;
public interface ProductRepository extends JpaRepository<Product,Long>{Page<Product> findByActiveTrueAndNameContainingIgnoreCaseOrActiveTrueAndCategoryContainingIgnoreCase(String name,String category,Pageable pageable);}
