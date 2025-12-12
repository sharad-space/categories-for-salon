package com.salon.services;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.salon.categaryRepo.CategaryReop;
import com.salon.dto.SalonDTO;
import com.salon.models.Categary;



@Service
public class CategaryServiceImpl implements CategaryService {
	
	@Autowired
	private CategaryReop categaryReop;

	@Override
	public Categary createCategary(Categary categary, SalonDTO salonDTO) {
		Categary newCategary= new Categary();
		newCategary.setName(categary.getName());
		newCategary.setSalonId(salonDTO.getId());
		newCategary.setImages(categary.getImages());
		Categary save = categaryReop.save(newCategary);
		
		return save;
	}

	@Override
	public Set<Categary> getAllCategariesBySalonId(Long id) {
		Set<Categary> bySalonId = categaryReop.findBySalonId(id);
		return bySalonId;
	}

	@Override
	public Categary getCategaryById(Long id) throws Exception {
	
		Categary categary = categaryReop.findById(id).get();
		if(categary==null) {
			throw new Exception("categary not found by "+ id);
		}
		
		return categary;
	}

	@Override
	public void deleteCategaryById(Long id,Long salonId) throws Exception {
		
		Categary categary = getCategaryById(id);
		if(categary.getSalonId()!=salonId) {
			throw new Exception("you don't have permission to delete");
		}
		
//		Categary categary = categaryReop.findById(id).get();
//		if(categary==null) {
//			throw new Exception("categary not found by "+ id);
//		}
//		
		categaryReop.deleteById(id);

	}

}
