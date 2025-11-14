package com.management;
import java.sql.*;
import java.util.*;

import com.exception.SlotNotAvailableException;
import com.model.ParkingSlot;

public class ParkingManagement
{
	Connection conn=DBConnectionManager.getConnection();
	
 public boolean insertReservationList(List<ParkingSlot> slots)
 {
	 boolean flag=false;
	 try
	 {
		 String sql="INSERT INTO parkingslot(slotId,location,isAvailable,price)values(?,?,?,?)";
		 PreparedStatement ps=conn.prepareStatement(sql);
		 for(ParkingSlot s:slots)
		 {
			 ps.setString(1,s.getSlotId());
			 ps.setString(2,s.getLocation());
			 ps.setBoolean(3,s.getIsAvailable());
			 ps.setDouble(4,s.getPrice());
			 int rows=ps.executeUpdate();
			 if(rows>0)
			 {
				flag=true;
			 }
		 } 
	 }
	 catch(Exception e)
	 {
		 e.printStackTrace();
	 }
	 return flag;
 }
 public List<ParkingSlot> retrieveReservationList()
 {
 	List<ParkingSlot> list=new ArrayList<>();
 	try
 	{
 	String sql="SELECT * FROM Parkingslot ";
 	PreparedStatement ps=conn.prepareStatement(sql);
 	ResultSet rs=ps.executeQuery();
 	
 	while(rs.next())
 	{
 	String id=rs.getString(1);
 	String locate=rs.getString(2);
 	Boolean available=rs.getBoolean(3);
 	double price=rs.getDouble(4);
 	
     ParkingSlot p=new ParkingSlot(id,locate,available,price);
 	list.add(p);
 	}
 	
 }
 	catch(Exception e)
 	{
 		e.printStackTrace();
 	}
 	return list;
 }
 @SuppressWarnings("unused")
public void updateSlotAvailable(String slotId,boolean status)
 {
	 int n=0;
	 try
	 {
		String sql="UPDATE parkingslot SET isAvailable=? WHERE slotId=?";
		PreparedStatement ps=conn.prepareStatement(sql);
		ps.setBoolean(1,status);
		ps.setString(2,slotId);
		n=ps.executeUpdate();
	 }
	 catch(Exception e)
	 {
		 e.printStackTrace();
	 }
}

public boolean deleteReservation(String slotId) throws SlotNotAvailableException
{
	boolean flag=false;
	try
	{
	String sql="DELETE FROM Parkingslot WHERE slotId=?";
	PreparedStatement ps=conn.prepareStatement(sql);
	ps.setString(1,slotId);
	int rows=ps.executeUpdate();
	if(rows>0)
	{
		flag=true;
	}
  }
	catch(SQLException e)
	{
		throw new SlotNotAvailableException("Sorry, you cannot delete the records because they are already referenced in the booking table."+e.getMessage());
	}
	return flag;
}

  public boolean checkSlotAvailable(String slotId) throws SlotNotAvailableException
  {
	 boolean flag = false;
	 try
	 {
		String sql="SELECT isAvailable FROM Parkingslot WHERE slotId=?";
		PreparedStatement ps=conn.prepareStatement(sql);
		ps.setString(1,slotId);
		ResultSet rs=ps.executeQuery();
		if(rs.next()) 
		{
			boolean status=rs.getBoolean("isAvailable");
			if(status)
			{
				flag=true;
			}
			else
			{
				flag=false;
			}
		}
	 }
		catch(SQLException e)
		{
			throw new SlotNotAvailableException("Error while retrieving Available status by slotId"+e.getMessage());
		}
		return flag;
	}
  
    public String getAvailableSlotId()throws SlotNotAvailableException
    {
    	String availableSlotId=null;
    	try
    	{
    		String sql="Select slotId from ParkingSlot where isAvailable=true";
    		PreparedStatement ps=conn.prepareStatement(sql);
    		ResultSet rs=ps.executeQuery();
    		while(rs.next())
    		{
    			String id=rs.getString("slotId");
    			List<String> availableSlots=new LinkedList<>();
    			availableSlots.add(id);
				availableSlotId=availableSlots.get(0);	
    		}
    	}
    	catch(SQLException e)
    	{
    		throw new SlotNotAvailableException("Error while retrieving slotId by available status"+e.getMessage());
    	}
    	return availableSlotId;
    }
    
    public List<ParkingSlot> getAllAvailableSlots()throws  SlotNotAvailableException
    {
    	List<ParkingSlot> availableSlots=new ArrayList<>();
    	try
    	{
    		String sql="Select * from ParkingSlot where isAvailable=true";
    		PreparedStatement ps=conn.prepareStatement(sql);
    		ResultSet rs=ps.executeQuery();
    		while(rs.next())
    		{
    			String id=rs.getString(1);
    			String locate=rs.getString(2);
    			Boolean available=rs.getBoolean(3);
    			double price=rs.getDouble(4);
    			
    		    ParkingSlot p=new ParkingSlot(id,locate,available,price);
    			availableSlots.add(p);
    		}
    	}
    	catch(SQLException e)
    	{
    		throw new SlotNotAvailableException("Error while retrieving ParkingSlot details by available status"+e.getMessage());
    	}
    	return availableSlots;
    }

}