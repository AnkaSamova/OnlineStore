package ru.team.core.service;

import ru.team.core.dto.ProductCreateDto;
import ru.team.core.dto.ProductDto;
import ru.team.core.dto.ProductUpdateDto;

import java.util.List;

public interface ProductCoreService {
    ProductDto getProductById(Long id);

    List<ProductDto> getAllProducts();

    ProductDto addProduct(ProductCreateDto productCreateDto);

    ProductDto updateProduct(ProductUpdateDto productUpdateDto);

    void deleteProduct(Long id);
}