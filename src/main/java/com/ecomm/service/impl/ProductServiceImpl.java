package com.ecomm.service.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.ecomm.dto.ProductDto;
import com.ecomm.entity.Product;
import com.ecomm.exception.AppException;
import com.ecomm.repository.ProductRepository;
import com.ecomm.request.ProductRequest;
import com.ecomm.request.ProductUpdateRequest;
import com.ecomm.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService{
	
	@Autowired
	private ProductRepository prepo;
	
	@Autowired
	private ModelMapper mapper;
	
	@Override
	public ProductDto addProduct(ProductRequest request) {
		Product product=mapper.map(request, Product.class);
		product=prepo.save(product);
		
		ProductDto dto=mapper.map(product, ProductDto.class);
		return dto;
	}
	
	@Override
	public List<ProductDto> getALLProducts() {
		List<Product> products = prepo.findAll();
		return products.stream()
			   .map(p->mapper.map(p,ProductDto.class))
			   .toList();
			   
	}

	@Override
	public ProductDto getProductById(Integer productId) {
		Product product=prepo.findById(productId).orElseThrow(()->new AppException("Product not found",HttpStatus.NOT_FOUND));
		return mapper.map(product, ProductDto.class);
	}

	@Override
	public ProductDto updateProduct(Integer productId, ProductUpdateRequest request) {
	Product product=prepo.findById(productId).orElseThrow(()->new AppException("Product not found",HttpStatus.NOT_FOUND));
		mapper.map(request, product);
	    product=prepo.save(product);
		return mapper.map(product, ProductDto.class);
	}

	@Override
	public void deleteById(Integer productId) {
	Product product=prepo.findById(productId).orElseThrow(()->new AppException("Product not found",HttpStatus.NOT_FOUND));
		prepo.deleteById(productId);
	}

	
}
