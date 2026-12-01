package com.warehouse.models;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
public class Amenities 
{
	@Id
	@GeneratedValue ( strategy = GenerationType.IDENTITY)
	private long id ;
	
	private String electricity ;
	
	private boolean fire_noc ;
	
	private int no_of_fan;
	
	private int no_of_light ;
	 
	private boolean p_backup ;

    private boolean office_space ;

    private boolean dock_levelers ;

    private int no_of_toilets ;

    private int truck_parking_slots ;

    private int bike_parking_slots ;

    private float length ;

    private float width ;

    private float side_height ;

    private float center_height ;

    private int no_of_docks ;

    private float height_of_dock ;

    private String flooring_type;

    private String furnicing_type;

    private boolean flexi_model ;
    
    
    @ManyToOne
    @JoinColumn(name = "warehouse_id", nullable=false) // FK column in DataWarehouse table
    @JsonIgnore
    private Datawarehouse warehouse;
}


