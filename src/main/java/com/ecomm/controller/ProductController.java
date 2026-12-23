package com.ecomm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ecomm.dto.ProductDto;
import com.ecomm.request.ProductRequest;
import com.ecomm.request.ProductUpdateRequest;
import com.ecomm.response.ApiResponse;
import com.ecomm.service.ProductService;

@RestController
public class ProductController {
	
	@Autowired
	private ProductService pservice;
 
	@PostMapping("/addProduct")
	public ResponseEntity<?> addProduct(@RequestBody ProductRequest request){
		ProductDto dto=pservice.addProduct(request);
		ApiResponse response=new ApiResponse("Product added successfully", dto, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/get")
	public ResponseEntity<?> getAllProducts(){
		List<ProductDto> dtoList=pservice.getALLProducts();
		ApiResponse response=new ApiResponse("List of products", dtoList, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/get/{productId}")
	public ResponseEntity<?> getProductById(@PathVariable Integer productId){
		ProductDto dto=pservice.getProductById(productId);
		ApiResponse response=new ApiResponse("Product By Id", dto, HttpStatus.OK);
		return ResponseEntity.ok(response);	
	}
	
	@PutMapping("/update/{productId}")
	public ResponseEntity<?> updateProductId(@RequestBody ProductUpdateRequest request,@PathVariable Integer productId){
		ProductDto dto=pservice.updateProduct(productId, request);
		ApiResponse response=new ApiResponse("Product updated successfully", dto, HttpStatus.OK);
		return ResponseEntity.ok(response);
		
	}
	@DeleteMapping("/delete/{productId}")
	public ResponseEntity<?> deleteById(@PathVariable Integer productId){
		pservice.deleteById(productId);
		ApiResponse response=new ApiResponse("Product deleted successfully", productId, HttpStatus.OK);
		return ResponseEntity.ok(response);
		
	}
}
