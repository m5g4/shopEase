package com.example.demo.Dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class ProductRequestDto {
	@NotNull(message = "name cant be null")
	private String name;
	@Min(value=0,message="the price cant,be less then zero(0)!")
	private Double price;
	public Object getName() {
		// TODO Auto-generated method stub
		return null;
	}
	public Object getBrandId() {
		// TODO Auto-generated method stub
		return null;
	}
	
}
