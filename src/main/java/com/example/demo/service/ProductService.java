package com.example.demo.service;
import java.util.List;

import com.example.demo.Dto.ProductRequestDto;
import com.example.demo.Dto.ProductResponseDto;


public interface ProductService {
	List<ProductResponseDto> getAllProduct();
	List<ProductResponseDto> getProductFilterPrice(Integer min,Integer max);
	
	ProductResponseDto getproductById(long id);
	ProductResponseDto addProduct(ProductRequestDto product);
	ProductResponseDto getProductById();
	ProductResponseDto getProductById(Long id);
	Object findById(Long id);

}
