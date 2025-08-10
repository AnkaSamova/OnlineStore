package ru.team.web.feign;

import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import ru.team.core.dto.ProductCreateDto;
import ru.team.core.dto.ProductDto;
import ru.team.core.dto.ProductUpdateDto;

import java.util.List;

@FeignClient(
        name = "ProductCore",
        url = "http://localhost:8080"
)
public interface ProductCoreServiceClient {
    @GetMapping("/api/v1/products/{id}")
    ProductDto getProductById(@PathVariable("id") Long id);

    @GetMapping("/api/v1/products")
    List<ProductDto> getAllProducts();

    @PostMapping("/api/v1/products")
    ProductDto addProduct(@RequestBody @Valid ProductCreateDto productCreateDto);

    @PutMapping("/api/v1/products")
    ProductDto updateProduct(@RequestBody @Valid ProductUpdateDto productUpdateDto);

    @DeleteMapping("/api/v1/products/{id}")
    void deleteProduct(@PathVariable("id") Long id);
}