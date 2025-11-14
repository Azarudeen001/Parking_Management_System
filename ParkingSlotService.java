package com.service;

import com.exception.*;

import java.util.*;
import com.management.ParkingManagement;
import com.model.ParkingSlot;

public class ParkingSlotService 
{
	ParkingManagement pm=new ParkingManagement();
	
	public List<ParkingSlot> addParkingSlot(ParkingSlot[] p)
	{
		List<ParkingSlot> park=new ArrayList<>();
		for(int i=0; i<p.length; i++)
		{
			park.add(p[i]);
		}
		return park;
	}
	
	
	public boolean addParkingSlotRecords(List<ParkingSlot> list)
	{
		boolean flag=pm.insertReservationList(list);
		return flag;
	}
	
	
	public List<ParkingSlot> retrieveParkingSlot() 
	{
	   List<ParkingSlot> slot= pm.retrieveReservationList();
	   return slot;
	}

	public boolean deleteParkingSlotRecords(String slotId) throws SlotNotAvailableException
	{
		try
		{
			boolean flag=pm.deleteReservation(slotId);
			return flag;
		}
		catch(Exception e)
		{
			throw new SlotNotAvailableException("Sorry this slot was already booked so can't delete the records");
		}
		
	}
	public  void updateParkingSlotRecords(String slotId,boolean status)
	{
		pm.updateSlotAvailable(slotId,status);
	}
	
	
	public boolean slotAvailable(String slotId) throws SlotNotAvailableException
	{
		boolean valid=pm.checkSlotAvailable(slotId);
		return valid;
	}
	
	public List<ParkingSlot> showAvailableSlots() throws SlotNotAvailableException
	{
		List<ParkingSlot> availables=new ArrayList<>();
		availables=pm.getAllAvailableSlots();
		if(availables.isEmpty())
		{
			throw new SlotNotAvailableException("No Slots Available For Currently");
		}
		return availables;
	}
	
}