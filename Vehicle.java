package com.model;

public class Vehicle {

	private String vehicleId;
	private String licenseNumber;
	private String vehicleType;
	public Vehicle(String vehicleId, String licenseNumber, String vehicleType) {
		super();
		this.vehicleId = vehicleId;
		this.licenseNumber = licenseNumber;
		this.vehicleType = vehicleType;
	}
	public String getVehicleId() {
		return vehicleId;
	}
	public void setVehicleId(String vehicleId) {
		this.vehicleId = vehicleId;
	}
	public String getLicenseNumber() {
		return licenseNumber;
	}
	public void setLicenseNumber(String licenseNumber) {
		this.licenseNumber = licenseNumber;
	}
	public String getVehicleType() {
		return vehicleType;
	}
	public void setVehicleType(String vehicleType) {
		this.vehicleType = vehicleType;
	}
	@Override
	public String toString() {
		return "Vehicle Id: "+vehicleId+"\nLicense Number: "+licenseNumber+"\nVehicle Type: "+vehicleType;
	}
	

}
