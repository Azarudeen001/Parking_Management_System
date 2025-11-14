package com.service;
import java.util.*;
import java.time.*;

import com.exception.SlotNotAvailableException;
import com.management.*;
import com.model.*;
import com.util.ApplicationUtil;


public class ParkingSlotBookingService {
	ParkingSlotBookingManagement psbm=new ParkingSlotBookingManagement();
	ParkingManagement pm=new ParkingManagement();
	public boolean idAlreadyParking(String vehicleId) throws SlotNotAvailableException
	{
		boolean flag=psbm.idAlreadyParkingRecords(vehicleId);
		return flag;
	}
	public ParkingSlotBooking addParkingSlotBooking(String vehicleId,String details)throws SlotNotAvailableException
	{
		String bookingId = ApplicationUtil.generateBookingId();
	    String slotId=pm.getAvailableSlotId();
	    String Id=vehicleId;
	    String[] parts=details.split(",");
	    LocalDateTime startTime=ApplicationUtil.convertDateTime(parts[0]);
	    LocalDateTime endTime=ApplicationUtil.convertDateTime(parts[1]);
	    String status="CONFIRMED";
	    ParkingSlotBooking P=new ParkingSlotBooking(bookingId,slotId,Id,startTime,endTime,status);
        return P;
	}
	
	public boolean addParkingSlotBookingRecords(ParkingSlotBooking p) throws SlotNotAvailableException
	{
		boolean records=psbm.addParkingSlotBookingRecords(p);
		return records;
	}
	public String viewBookingStatusRecords(String bookingId) throws SlotNotAvailableException
	{
		String status=psbm.viewBookingStatus(bookingId);
		return status;
	}
	public List<ParkingSlotBooking> showAllParkingBooking() throws SlotNotAvailableException
	{
		List<ParkingSlotBooking> allSlots=new ArrayList<>();
		allSlots=psbm.showAllParkingBookingRecords();
		return allSlots;
	}

	
	public boolean cancelParkingBookingRecords(String bookingId) throws SlotNotAvailableException
	{
		boolean records=psbm.cancelParkingBooking(bookingId);
		return records;
	}
	
	public void updateSlotStatus(String bookingId) throws SlotNotAvailableException 
	{
		psbm.updateSlotBookingStatus(bookingId);
	}
	public void deletebookingdetails() throws SlotNotAvailableException
	{
		psbm.deletebookingRecords();
	}
	
	public void updateBookingStatus() throws SlotNotAvailableException
	{
		psbm.updateBookingStatusRecord();
	}

}