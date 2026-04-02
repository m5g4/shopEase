package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Brand;
import java.util.List;

public interface BrandRepo extends JpaRepository<Brand,Long>{

	List<Brand> findByPriceBetween(int first,int second);
	
}