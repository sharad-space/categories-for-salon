package com.salon.models;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Categary {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idLong;
	
	@Column(nullable  = false)
	private String name;
	
	private String images;
	
	@Column(nullable = false)
	private Long salonId;
}
