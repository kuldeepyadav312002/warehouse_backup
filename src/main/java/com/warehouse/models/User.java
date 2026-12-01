package com.warehouse.models;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique=true)
    private String phone;
    private String firstName;
    private String lastName;
    private String photo;
    private String email;
    private String additionalPhone;
    private String starRating;
    private String comment;
    private String status;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Datawarehouse> dataWarehouses = new ArrayList<>();
    
//    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
//    private List<ExpressInterest> interest = new ArrayList<>();
    
    
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private UserLocation location;


    // Getters and Setters

    public UserLocation getLocation() {
		return location;
	}

	public void setLocation(UserLocation location) {
		this.location = location;
	}

	public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAdditionalPhone() {
        return additionalPhone;
    }

    public void setAdditionalPhone(String additionalPhone) {
        this.additionalPhone = additionalPhone;
    }

    public String getStarRating() {
        return starRating;
    }

    public void setStarRating(String starRating) {
        this.starRating = starRating;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<Datawarehouse> getDataWarehouses() {
        return dataWarehouses;
    }

    public void setDataWarehouses(List<Datawarehouse> dataWarehouses) {
        this.dataWarehouses = dataWarehouses;
    }
}
