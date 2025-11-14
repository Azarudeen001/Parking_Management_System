package com.service;

import java.util.*;

import com.exception.SlotNotAvailableException;
import com.management.VehicleManagement;
import com.model.Vehicle;

public class VehicleService {
	VehicleManagement vm=new VehicleManagement();
	
	public List<Vehicle> addVehicle(Vehicle[] v)
	{
		List<Vehicle> vehicle=new ArrayList<>();
		for(int i=0;i<v.length;i++)
		{
			vehicle.add(v[i]);
		}
		return vehicle;
	}
	 
	public boolean addVehicleRecords(List<Vehicle> list) throws SlotNotAvailableException
	{
		boolean flag=vm.insertVehicles(list);
		return flag;
	}
	 
	public boolean deleteVehicleRecords(String vehicleId) throws SlotNotAvailableException
	{
		try
		{
			boolean flag=vm.deleteVehicle(vehicleId);
			return flag;
		}
		catch(Exception e)
		{
			throw new SlotNotAvailableException("Sorry can't delete records your vehicle was at parking");
		}
		
	}
	
	public List<Vehicle> retrieveVehicleById(String vehicleId) throws SlotNotAvailableException
	{
		List<Vehicle> list=vm.getVehicleId(vehicleId);
		return list;
	}
	
	public List<Vehicle> retrieveVehicleByType(String vehicleType) throws SlotNotAvailableException
	{
		List<Vehicle> list=vm.getVehicleByType(vehicleType);
		return list;
	}
	
	public boolean idExistsCheck(String vehicleId) throws SlotNotAvailableException
	{
		boolean flag=vm.idExistsChecking(vehicleId);
		return flag;
	}
}