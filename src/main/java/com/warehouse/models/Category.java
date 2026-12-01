package com.warehouse.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Setter
@Getter
@NoArgsConstructor
@Entity
public class Category {

	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private int id;
	private String c_Name;
	private String price;
	private String description;
	
	
}
