package com.management;

import java.sql.*;
import java.util.*;

import com.exception.SlotNotAvailableException;
import com.model.Vehicle;

public class VehicleManagement {
	
	Connection conn=DBConnectionManager.getConnection();
	
	public boolean insertVehicles(List<Vehicle> vehicles) throws SlotNotAvailableException
	{
		boolean flag=false;
		try
		{
			
			String sql="INSERT INTO Vehicle(vehicleId,licenseNumber,vehicleType)values(?,?,?)";
			PreparedStatement pt=conn.prepareStatement(sql);
			for(Vehicle v: vehicles) {
				pt.setString(1, v.getVehicleId());
				pt.setString(2, v.getLicenseNumber());
				pt.setString(3, v.getVehicleType());
				int n=pt.executeUpdate();
				if(n>0)
				{
					flag=true;
				}
			}
			
		}
		catch (SQLException e) {
        	throw new SlotNotAvailableException("Error while inserting the vehicle details "+e.getMessage());
        }
		return flag;
		
	}
	
	public boolean deleteVehicle(String vehicleId) throws SlotNotAvailableException
	{
		boolean flag=false;
		try
		{
		  
		  String sql="DELETE FROM Vehicle WHERE vehicleId= ?";
		  PreparedStatement pt=conn.prepareStatement(sql);
		  
		  pt.setString(1, vehicleId);
		  int n=pt.executeUpdate();  
		  if(n>0)
		  {
			  flag=true;
		  }
		}
		catch (SQLException e) {
        	throw new SlotNotAvailableException("Error while deleting vehicle ID "+e.getMessage());
        }
		return flag;
		
	}
		
		
		
	public List<Vehicle> getVehicleId(String vehicleId) throws SlotNotAvailableException
	{
		List<Vehicle> vehicles=new ArrayList<>();
		try
		{
			
		String sql="SELECT * FROM Vehicle WHERE vehicleId=?";
		PreparedStatement pt=conn.prepareStatement(sql);
		
		pt.setString(1, vehicleId);
		ResultSet rs=pt.executeQuery();
		while(rs.next())
		{
			String id=rs.getString(1);
			String num=rs.getString(2);
			String type=rs.getString(3);
			Vehicle v=new Vehicle(id,num,type);
			
			vehicles.add(v);
		}
		}
		catch (SQLException e) {
        	throw new SlotNotAvailableException("Error while getting vehicle ID "+e.getMessage());
        }
		return vehicles;
	}
	
	
	
	public List<Vehicle> getVehicleByType(String vehicleType) throws SlotNotAvailableException
	{
		List<Vehicle> vehicles=new ArrayList<>();
		try
		{
			
		String sql="SELECT * FROM Vehicle WHERE vehicleType=?";
		PreparedStatement pt=conn.prepareStatement(sql);
		
		pt.setString(1,vehicleType);
		ResultSet rs=pt.executeQuery();
		while(rs.next())
		{
			String id=rs.getString(1);
			String num=rs.getString(2);
			String type=rs.getString(3);
			Vehicle v=new Vehicle(id,num,type);
			
			vehicles.add(v);
		}
		}
		catch (SQLException e) {
        	throw new SlotNotAvailableException("Error while getting vehicle Type "+e.getMessage());
        }
		
		return vehicles;
	}
	public boolean idExistsChecking(String vehicleId) throws SlotNotAvailableException
    {
    	boolean flag=false;
    	try
    	{
    		String sql="Select vehicleId from Vehicle where vehicleId=?";
    		PreparedStatement pt=conn.prepareStatement(sql);
    		pt.setString(1,vehicleId);
    		ResultSet rs=pt.executeQuery();
    		if(rs.next())
    		{
    			flag=true;
    		}
    	}
    	catch (SQLException e) {
        	throw new SlotNotAvailableException("Error while checking ID exists "+e.getMessage());
        }
    	return flag;
    }
		
}