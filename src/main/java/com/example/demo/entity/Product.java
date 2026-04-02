package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Product{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	private Double price;
@ManyToOne
@JoinColumn(name="products")
@JsonBackReference
	private Brand brand;
public Object getId() {
	// TODO Auto-generated method stub
	return null;
}
public Object getName() {
	// TODO Auto-generated method stub
	return null;
}
public void setName(Object name2) {
	// TODO Auto-generated method stub
	
}
public void setBrand(Brand brand2) {
	// TODO Auto-generated method stub
	
}
	
}