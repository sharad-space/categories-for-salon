package com.salon.services;

import java.util.Set;

import com.salon.dto.SalonDTO;
import com.salon.models.Categary;

public interface CategaryService {
	
	Categary createCategary(Categary categary,SalonDTO salonDTO);
	Set<Categary> getAllCategariesBySalonId(Long id);
	Categary getCategaryById(Long id) throws Exception;
	void deleteCategaryById(Long id,Long salonId) throws Exception;

}
