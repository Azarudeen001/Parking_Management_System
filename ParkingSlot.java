package com.model;
public class ParkingSlot {
		// TODO Auto-generated constructor stub
		 private String slotId;
		 private String location;
		 private boolean isAvailable;
		 private double price;
	public ParkingSlot(String slotId, String location, boolean isAvailable, double price) {
		super();
		this.slotId = slotId;
		this.location = location;
		this.isAvailable = isAvailable;
		this.price = price;
	}

	public String getSlotId() {
		return slotId;
	}
	public void setSlotId(String slotId) {
		this.slotId = slotId;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public boolean getIsAvailable() {
		return isAvailable;
	}
	public void setIsAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}

		 @Override
		 public String toString() {
			return "slotId=" + slotId + "\nlocation=" + location + "\nisAvailable=" + isAvailable

					+ "\nprice=" + price +"\n";

		 }

		
	}
