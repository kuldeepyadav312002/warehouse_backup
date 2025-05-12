package com.warehouse.models;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Datawarehouse {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String whouseAddress;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getWhouseAddress() {
		return whouseAddress;
	}
	public void setWhouseAddress(String whouseAddress) {
		this.whouseAddress = whouseAddress;
	}
	public String getWhouseType() {
		return whouseType;
	}
	public void setWhouseType(String whouseType) {
		this.whouseType = whouseType;
	}
	public String getConsType() {
		return consType;
	}
	public void setConsType(String consType) {
		this.consType = consType;
	}
	public String getWhouseFloor() {
		return whouseFloor;
	}
	public void setWhouseFloor(String whouseFloor) {
		this.whouseFloor = whouseFloor;
	}
	public String getWhouseCarpetAria() {
		return whouseCarpetAria;
	}
	public void setWhouseCarpetAria(String whouseCarpetAria) {
		this.whouseCarpetAria = whouseCarpetAria;
	}
	public Integer getIsAvaiable() {
		return isAvaiable;
	}
	public void setIsAvaiable(Integer isAvaiable) {
		this.isAvaiable = isAvaiable;
	}
	public String getWhouseRent() {
		return whouseRent;
	}
	public void setWhouseRent(String whouseRent) {
		this.whouseRent = whouseRent;
	}
	public String getWhouseMaintenance() {
		return whouseMaintenance;
	}
	public void setWhouseMaintenance(String whouseMaintenance) {
		this.whouseMaintenance = whouseMaintenance;
	}
	public String getWhouseExpected() {
		return whouseExpected;
	}
	public void setWhouseExpected(String whouseExpected) {
		this.whouseExpected = whouseExpected;
	}
	public String getWhouseToken() {
		return whouseToken;
	}
	public void setWhouseToken(String whouseToken) {
		this.whouseToken = whouseToken;
	}
	public String getWhouseLockin() {
		return whouseLockin;
	}
	public void setWhouseLockin(String whouseLockin) {
		this.whouseLockin = whouseLockin;
	}
	public String getWhouseName() {
		return whouseName;
	}
	public void setWhouseName(String whouseName) {
		this.whouseName = whouseName;
	}
	public String getWhouseFilepath() {
		return whouseFilepath;
	}
	public void setWhouseFilepath(String whouseFilepath) {
		this.whouseFilepath = whouseFilepath;
	}
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	public LocalDateTime getDateTime() {
		return dateTime;
	}
	public void setDateTime(LocalDateTime dateTime) {
		this.dateTime = dateTime;
	}
	
	private String userId;
	private String whouseType;
	private String consType;
	private String whouseFloor;
	private String whouseCarpetAria;
	private Integer isAvaiable;
	private String whouseRent;
	private String whouseMaintenance;
	private String whouseExpected;
	private String whouseToken;
	private String whouseLockin;
	private String whouseName;
	private String whouseFilepath;
	private String mobile;
    private LocalDateTime dateTime;

	
	
}