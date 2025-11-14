package com.util;

import java.io.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

import com.exception.SlotNotAvailableException;
import com.model.ParkingSlot;
import com.model.ParkingSlotBooking;
import com.model.Vehicle;
@SuppressWarnings("unused")
public class ApplicationUtil 
{
    public Vehicle[] parseDetailsVehicle(String[] vehicles)
	{
		Vehicle[] v=new Vehicle[vehicles.length];
		for(int i=0;i<vehicles.length;i++)
		{
			String vehicleId=ApplicationUtil.generateVehicleId();
			String[] parts=vehicles[i].split(",");
			String licenseNumber=parts[0];
			String vehicleType=parts[1];
			v[i]=new Vehicle(vehicleId,licenseNumber,vehicleType);	
		}
		return v; 
	}
    private static final String counterfile="counter.txt";
    private static final AtomicInteger counter=new AtomicInteger(loadLastVehicleId());
	public static String generateVehicleId()
	{
		int id=counter.incrementAndGet();
		saveLastVehicleId(id);
		return "V"+id;
	}
	public static int loadLastVehicleId()
	{
		try(BufferedReader reader = new BufferedReader(new FileReader(counterfile)))
		{
			return Integer.parseInt(reader.readLine());
		}
		catch(Exception e)
		{
			return 1000;
		}
	}
	
	public static void saveLastVehicleId(int lastVehicleId)
	{
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(counterfile)))
		{
			writer.write(Integer.toString(lastVehicleId));
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	private static final String bookingSlotCounterFile = "slotCounter.txt";
	private static final AtomicInteger bookingSlotCounter= new AtomicInteger(loadLastSlotBookingId());
	
	public static String generateSlotId() throws SlotNotAvailableException
	{
		int id=bookingSlotCounter.incrementAndGet();
		saveLastSlotBookingId(id);
		return "S"+id;
	}

	public static int loadLastSlotBookingId()
	{
		try(BufferedReader reader = new BufferedReader(new FileReader(bookingSlotCounterFile)))
		{
			return Integer.parseInt(reader.readLine());
		}
		catch(Exception e)
		{
			return 1000;
		}
	}
	
	public static void saveLastSlotBookingId(int lastSlotId) throws SlotNotAvailableException
	{
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(bookingSlotCounterFile)))
		{
			writer.write(Integer.toString(lastSlotId));
		}
		catch(Exception e)
		{
			throw new SlotNotAvailableException(e.getMessage());
		}
	}
	public ParkingSlot[] parseDetailsofSlot(String[] parkingSlotDetails) throws SlotNotAvailableException
	{
		ParkingSlot[] p=new ParkingSlot[parkingSlotDetails.length];
		for(int i=0;i<parkingSlotDetails.length;i++)
		{
			String slotId=ApplicationUtil.generateSlotId();
			String[] parts=parkingSlotDetails[i].split(",");
			String location=parts[0];
			boolean isAvailable=Boolean.parseBoolean(parts[1]);
			double price=Double.parseDouble(parts[2]);
			p[i]=new ParkingSlot(slotId,location,isAvailable,price);
		}
		return p;
	}
	private static final String bookingIdCounterFile="bookingCounter.txt";
	private static final AtomicInteger bookingCounter = new AtomicInteger(loadLastBookingId());
	
	public static String generateBookingId() throws SlotNotAvailableException
	{
		int id = bookingCounter.incrementAndGet();
		saveLastBookingId(id);
		return "B" + id;
	}
	
	public static int loadLastBookingId()
	{
		try(BufferedReader reader = new BufferedReader(new FileReader(bookingIdCounterFile)))
		{
			return Integer.parseInt(reader.readLine());
		}
		catch(Exception e)
		{
			return 1000;
		}
	}
	
	public static void saveLastBookingId(int lastBookingId) throws SlotNotAvailableException
	{
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(bookingIdCounterFile)))
		{
			writer.write(Integer.toString(lastBookingId));
		}
		catch(Exception e)
		{
			throw new SlotNotAvailableException(e.getMessage());
		}
	}
	
	 public static LocalDateTime convertDateTime(String time) throws SlotNotAvailableException
	 {
          DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

          LocalDateTime dateTime=null;
          try {
              dateTime = LocalDateTime.parse(time, format);
              
          }
          catch(Exception e)
          {
        	  throw new SlotNotAvailableException(e.getMessage());
          }
          return dateTime;
	 }

	 
		
  }