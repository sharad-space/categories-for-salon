package com.salon.categaryRepo;


import java.util.Set;

import org.springframework.data.jpa.repository.JpaRepository;

import com.salon.models.Categary;

public interface CategaryReop extends JpaRepository<Categary, Long> {
	
	Set<Categary> findBySalonId(Long salonId);

}
