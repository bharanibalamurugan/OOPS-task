package com.wipro.plms.entity;

public class Vehicle {
	
	 private String vehicleNumber;
	 private String vehicleType ;
	public Vehicle(String vehicleNumber, String vehicleType) {
		super();
		this.vehicleNumber = vehicleNumber;
		this.vehicleType = vehicleType;
	}
	public String getVehicleNumber() {
		return vehicleNumber;
	}
	public void setVehicleNumber(String vehicleNumber) {
		this.vehicleNumber = vehicleNumber;
	}
	public String getVehicleType() {
		return vehicleType;
	}
	public void setVehicleType(String vehicleType) {
		this.vehicleType = vehicleType;
	}
	

}
