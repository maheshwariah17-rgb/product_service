package com.ecomm.service;

import java.util.List;

import com.ecomm.dto.ProductDto;
import com.ecomm.request.ProductRequest;
import com.ecomm.request.ProductUpdateRequest;

public interface ProductService {
	
	public ProductDto addProduct(ProductRequest request);
	
	public List<ProductDto> getALLProducts();
	
	public ProductDto getProductById(Integer productId);
	
	public ProductDto updateProduct(Integer productId, ProductUpdateRequest request);
	
	public void deleteById(Integer productId);
	
}
