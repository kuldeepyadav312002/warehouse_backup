package com.warehouse.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@NoArgsConstructor
@Entity
public class Datawarehouse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String whouseAddress;
    private String whouseType;
    private String consType;
    private String whouseFloor;
    private String whouseCarpetAria;
    private boolean isAvaiable;
    private String whouseRent;
    private String whouseMaintenance;
    private String whouseExpected;
    private String noOfFloor;
    private String securityDep;
	private String totalAmount;
    private String whouseLockin;
    private String whouseName;
    @ElementCollection
    private List<String> whouseFilepath = new ArrayList<>();
	private String videoFilepath;
    private Double latitude;
    private Double longitude;
    private String mobile;
    private LocalDateTime dateTime;

    
    
    // Many-to-One relationship with User
    @ManyToOne
    @JoinColumn(name = "user_id", nullable=false) // FK column in DataWarehouse table
    @JsonIgnore
    private User user;
   
    @OneToMany(mappedBy = "warehouse", cascade = CascadeType.ALL)
    private List<Amenities> amenities = new ArrayList<>();
    
    @OneToMany(mappedBy = "warehouse", cascade = CascadeType.ALL)
    private List<ExpressInterest> interests = new ArrayList<>();
    }
