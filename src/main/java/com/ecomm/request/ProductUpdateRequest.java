package com.ecomm.request;

import lombok.Data;

@Data
public class ProductUpdateRequest {

	private String productName;
	
	private Double productPrice;
}
