package com.warehouse.models;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@NoArgsConstructor

public class SCategory {
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private int id;
	private String S_Cname;
	private String price;
	private String photo;
	private String Date;
	private String Weight;
	
	
	

}
