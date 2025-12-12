package com.salon.controllers;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.salon.dto.SalonDTO;
import com.salon.models.Categary;
import com.salon.services.CategaryService;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
	
	@Autowired
	private CategaryService categaryService;
	
	
	@PostMapping
	public ResponseEntity<Categary> createCategory(@RequestBody Categary categary){
		
		SalonDTO salonDTO=new SalonDTO();
		salonDTO.setId(1L);
		Categary savedCategary = categaryService.createCategary(categary, salonDTO);
		
		return ResponseEntity.ok(savedCategary);
		
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteCategory(@PathVariable Long id) throws Exception{
		
		SalonDTO salonDTO=new SalonDTO();
		salonDTO.setId(1L);
		
		categaryService.deleteCategaryById(id, salonDTO.getId());
		
		return ResponseEntity.ok("Category deleted successfull");
		
	}
	
	@GetMapping("/salon/{id}")
	public ResponseEntity<Set<Categary>> getCategoriesBySalon(@PathVariable Long id){
		
		return ResponseEntity.ok(categaryService.getAllCategariesBySalonId(id));
	}
	
	
	@GetMapping("/{id}")
	public ResponseEntity<Categary> getCategoriesById(@PathVariable Long id) throws Exception{
		
		return ResponseEntity.ok(categaryService.getCategaryById(id));
	}
//	
//	@GetMapping("/{id}")
//	public ResponseEntity<Categary> getCategoryById(@PathVariable Long id) throws Exception{
//		
//		Categary categary = categaryService.getCategaryById(id);
//		if(categary==null) {
//			throw new Exception("Category not found");
//		}
//		
//		return ResponseEntity.ok(categary);
//	}
	

}
