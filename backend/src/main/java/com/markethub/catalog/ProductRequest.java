package com.markethub.catalog;
import jakarta.validation.constraints.*;import java.math.BigDecimal;
public record ProductRequest(@NotBlank String name,@NotBlank String category,@NotNull @DecimalMin("0.01") BigDecimal price,String description,String emoji,@Min(0) Integer stock){}
