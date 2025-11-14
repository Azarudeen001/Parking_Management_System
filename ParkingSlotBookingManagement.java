package com.management;
import java.sql.*;

import java.time.*;
import java.util.*;
import java.time.format.DateTimeFormatter;

import com.exception.SlotNotAvailableException;
import com.model.*;
@SuppressWarnings("unused")
public class ParkingSlotBookingManagement {

	
		Connection conn = DBConnectionManager.getConnection();
		public boolean idAlreadyParkingRecords(String vehicleId)throws SlotNotAvailableException
		{
			boolean flag=false;
			String status=null;
	    	try
	    	{
	    		String sql="Select status from parkingslotbooking where vehicleId=?";
	    		PreparedStatement pt=conn.prepareStatement(sql);
	    		pt.setString(1,vehicleId);
	    		ResultSet rs=pt.executeQuery();
	    		if(rs.next())
	    		{
	    			status=rs.getString("status");
	    			if(status.equalsIgnoreCase("Confirmed"))
		    		{
		    			flag=true;
		    		}
//	    			flag=true;
	    		}
	    		
	    	}
	    	catch(SQLException e)
	    	{
	    		throw new SlotNotAvailableException("Error while retrieving ParkingSLotBooking details by vehlicleid"+e.getMessage());
	    	}
	    	return flag;
		}
		
		public boolean addParkingSlotBookingRecords(ParkingSlotBooking p)throws SlotNotAvailableException
		{
			boolean flag=false;
			try
			{
				String sql="INSERT INTO ParkingSlotBooking(bookingId,slotId,vehicleId,startTime,endTime,status)VALUES(?,?,?,?,?,?)";
				PreparedStatement pt=conn.prepareStatement(sql);
				pt.setString(1,p.getBookingId());
				pt.setString(2,p.getSlotId());
				pt.setString(3,p.getVehicleId());
				pt.setObject(4,p.getStartTime());
				pt.setObject(5,p.getEndTime());
				pt.setString(6,"Confirmed");
				
					int n=pt.executeUpdate();
					if(n>0)
					 {
						flag=true;
					 }
			}
					catch(SQLException e)
					 {
						throw new  SlotNotAvailableException("Error while inserting the Parking slot booking details"+e.getMessage());
					 }
					return flag;
					
		}
		public String viewBookingStatus(String bookingId)throws SlotNotAvailableException
		{
			
			String status=null;
			try
			{
				String sql="SELECT status FROM ParkingSlotBooking WHERE bookingId=?";
				PreparedStatement pt=conn.prepareStatement(sql);
				pt.setString(1,bookingId);
				
				ResultSet rs=pt.executeQuery();
				if(rs.next())
				{
					status=rs.getString("status");
				}
			}
			catch(SQLException e)
			 {
				throw new SlotNotAvailableException("Error while retrieving the status by Booking id"+e.getMessage());
			 }
			return status;

		}
		public List<ParkingSlotBooking> showAllParkingBookingRecords()throws SlotNotAvailableException
		{
			List<ParkingSlotBooking> allSlots=new ArrayList<>();
			try
			{
				String sql="Select*from ParkingSlotBooking";
				PreparedStatement pt=conn.prepareStatement(sql);
				ResultSet rs=pt.executeQuery();
				while(rs.next())
				{
					String bookingId=rs.getString(1);
					String slotId=rs.getString(2);
					String vehicleId=rs.getString(3);
					Timestamp t=rs.getTimestamp(4);
					LocalDateTime startTime=t.toLocalDateTime();
					Timestamp ts=rs.getTimestamp(5);
					LocalDateTime endTime=ts.toLocalDateTime();
					String status=rs.getString(6);
					ParkingSlotBooking psb=new ParkingSlotBooking(bookingId,slotId,vehicleId,startTime,endTime,status);
					allSlots.add(psb);
				}
			}
			catch(SQLException e)
			{
				throw new  SlotNotAvailableException("Error while retrieving the parkingslotbooking details "+e.getMessage());
			}
			return allSlots;
		}

		public boolean cancelParkingBooking (String  bookingId)throws SlotNotAvailableException
		{
			boolean flag=false;
			try
			{
				String sql="UPDATE ParkingSlotBooking SET status='Canceled' WHERE bookingId=?";
				PreparedStatement pt=conn.prepareStatement(sql);
				
				pt.setString(1,bookingId);
				int n=pt.executeUpdate();
				if(n>0)
				{
					flag=true;
				}
			}
				catch(SQLException e)
				 {
					throw new SlotNotAvailableException("Error while updating the status by booking id "+e.getMessage());
				 }
				return flag;

		}
		
		
		public void updateSlotBookingStatus(String bookingId)throws SlotNotAvailableException
		{
			String slotId=null;
			try
			{
				String sql="Select slotId from parkingslotbooking where bookingId=?";
				PreparedStatement pt=conn.prepareStatement(sql);
				pt.setString(1,bookingId);
				ResultSet rs=pt.executeQuery();
				while(rs.next())
				{
					slotId=rs.getString("slotId");
				}
			}
			catch(SQLException e)
			{
				throw new  SlotNotAvailableException("Error while retrieving the slotId by bookingId "+e.getMessage());
			}
			try
			{
				String sql="UPDATE ParkingSlot SET isAvailable=true where slotId=?";
				PreparedStatement pt=conn.prepareStatement(sql);
				pt.setString(1,slotId);
				int no=pt.executeUpdate();
				
			}
				catch(SQLException e)
			 	{
					throw new SlotNotAvailableException("Error while updating the available status by slotID "+e.getMessage());
			 	}
		}
		
		
		
		
		
		public void deletebookingRecords()throws  SlotNotAvailableException
		{
			try
			{
				String sql="delete from parkingslotbooking where status=\"Canceled\";";
				PreparedStatement pt=conn.prepareStatement(sql);
				int row=pt.executeUpdate();
			}
			catch(SQLException e)
			{
				throw new  SlotNotAvailableException("Error while deleing the parking slot booking details by status "+e.getMessage());
			}
		}
		
		public void updateBookingStatusRecord()throws  SlotNotAvailableException
		{
			try
			{
				String sql="update parkingslotbooking set status=\"Completed\";";
				PreparedStatement pt=conn.prepareStatement(sql);
				int row=pt.executeUpdate();
			}
			catch(Exception e)
			{
				throw new  SlotNotAvailableException("Error while updating the parkingslotbooking details by status "+e.getMessage());
			}
		}
		
	}