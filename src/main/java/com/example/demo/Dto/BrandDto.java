package com.example.demo.Dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BrandDto {
	private Long id;
	@NotNull(message="name cant be null")
 private String name;
}
