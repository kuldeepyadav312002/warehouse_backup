package com.warehouse.models;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ExpressInterest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String phone;
    private String companyName;
    private String designation;

    private String dateOfPossession; // Immediate / Within 15 days / Within 30 days / Within 60 days

    private String date;  // format: dd/MM/yyyy
    private String time;  // format: hh:mm a

    @Column(length = 1000)
    private String message;
    
//    @ManyToOne
//    @JoinColumn(name = "user_id", nullable=false) // FK column in DataWarehouse table
//    @JsonIgnore
//    private User user;
    
    @ManyToOne
    @JoinColumn(name = "warehouse_id", nullable=false) // FK column in DataWarehouse table
    @JsonIgnore
    private Datawarehouse warehouse;
}
