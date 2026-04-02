package com.example.demo.service;

import java.util.List;

import com.example.demo.Dto.ProductRequestDto;
import com.example.demo.Dto.ProductResponseDto;
import com.example.demo.entity.Product;
import com.example.demo.repo.BrandRepo;
import com.example.demo.repo.ProductRepo;

public  class ProductServiceImpl implements ProductService {

	ProductRepo  productRepo;
	BrandRepo brandRepo;
	
	public ProductServiceImpl(ProductRepo productRepo, BrandRepo brandRepo){
		
		this.productRepo=productRepo;
		this.brandRepo=brandRepo;
}
	private ProductResponseDto mapTodto(Product product) {
		
		ProductResponseDto resDto = new ProductResponseDto();
		resDto.setId(product.getId());
		resDto.setName(product.getName());
		resDto.setName(product.getName());
		return resDto;
		
		
	}
		
	

	@Override
	public ProductResponseDto getProductById(Long id) {
		// TODO Auto-generated method stub
		Product product = productRepo.findById(id)
				.orElseThrow(
						()->new RuntimeException(
								"Product with id"+id+"not found!"));
		return mapTodto(product);
	}

	@Override
	public List<ProductResponseDto> getProductFilterPrice(Integer min, Integer max) {

	    List<Product> products = productRepo.findByPriceBetween(min, max);

	    return products.stream()
	            .map(this::mapToDto)
	            .toList();
	}

	@Override
	public ProductResponseDto getproductById(long id) {
		// TODO Auto-generated method stub

	    
		return null;
	}

	@Override
	public ProductResponseDto addProduct(ProductRequestDto product) {
		List<Product>products =productRepo.findAll();
		return null;
	}
	@Override
	public List<ProductResponseDto> getAllProduct() {
		// TODO Auto-generated method stub
		List <Product> products = productRepo.findAll();
		return products.stream().map(this::mapToDto).toList();
	}
	@Override
	public ProductResponseDto getProductById() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public Object findById(Long id) {
		// TODO Auto-generated method stub
		return null;
	}
}


       