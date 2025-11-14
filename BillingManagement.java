package com.management;
import com.exception.SlotNotAvailableException;
import com.model.Billing;
import com.model.ParkingSlot;
import com.model.ParkingSlotBooking;
import com.util.*;
import java.sql.*;
import java.time.*;
import java.util.*;

@SuppressWarnings("unused")
public class BillingManagement {
	Connection con = DBConnectionManager.getConnection();

    // Insert a new bill into the database
    public boolean insertBillRecord(Billing bill) throws SlotNotAvailableException{
    	boolean flag=false;
        try {
        	String query = "INSERT INTO Billing (bookingId, startTime, endTime, totalBill, billDate,billingStatus) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
//            ps.setInt(1, bill.getBillId());
            ps.setString(1, bill.getBookingId());
            ps.setTimestamp(2, Timestamp.valueOf(bill.getStartTime()));
            ps.setTimestamp(3, Timestamp.valueOf(bill.getEndTime()));
            ps.setDouble(4, bill.getTotalBill());
            ps.setTimestamp(5, Timestamp.valueOf(bill.getBillDate()));
            ps.setString(6, "Unpaid");
            ps.executeUpdate();
            flag=true;
        } catch (SQLException e) {
           throw new SlotNotAvailableException("Error while inserting the billing records "+e.getMessage());
            
        }
        return flag;
    }

//     Retrieve all bills
    public List<Billing> retrieveAllBills()throws SlotNotAvailableException {
        List<Billing> bills = new ArrayList<>();
        Billing bill=null;
        Connection con = DBConnectionManager.getConnection();
        String query = "SELECT * FROM Billing";
        try {
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery();
            while (rs.next()) {
            	int billId=rs.getInt(1);
            	String bookingId=rs.getString(2);
            	LocalDateTime startTime=rs.getTimestamp(3).toLocalDateTime();
            	LocalDateTime endTime=rs.getTimestamp(4).toLocalDateTime();
            	double totalBill=rs.getDouble(5);
            	LocalDateTime billDate=rs.getTimestamp(6).toLocalDateTime();
            	String billStatus=rs.getString(7);
            	bill=new Billing(billId,bookingId,startTime,endTime,totalBill,billDate,billStatus);
                bills.add(bill);
            }
        } catch (SQLException e) {
        	throw new SlotNotAvailableException("Error while retrieving the all bills "+e.getMessage());
        }
        return bills;
    }

    // Retrieve a single bill by booking ID
    public Billing getBillByBillId(int billId) throws SlotNotAvailableException {
        Billing bill = null;
        Connection con = DBConnectionManager.getConnection();
        try 
        {
        	String query = "SELECT * FROM Billing WHERE billId=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, billId);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
            	int billsId=rs.getInt(1);
            	String bookingId1=rs.getString(2);
            	LocalDateTime startTime=rs.getTimestamp(3).toLocalDateTime();
            	LocalDateTime endTime=rs.getTimestamp(4).toLocalDateTime();
            	double totalBill=rs.getDouble(5);
            	LocalDateTime billDate=rs.getTimestamp(6).toLocalDateTime();
            	String billStatus=rs.getString(7);
            	bill=new Billing(billsId,bookingId1,startTime,endTime,totalBill,billDate,billStatus);
            }
        } catch (SQLException e) {
        	throw new SlotNotAvailableException("Error while retrieving bill by the bill ID "+e.getMessage());
        }
        return bill;
        
    }
    public boolean isSlotAvailableForExtension(String slotId, LocalDateTime currentEndTime, int extraHours) throws SlotNotAvailableException {
        String query = "SELECT * FROM ParkingSlotBooking " +
                       "WHERE slotId = ? AND startTime < DATE_ADD(?, INTERVAL ? HOUR) AND endTime > ?";
        try (Connection con = DBConnectionManager.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, slotId);
            ps.setTimestamp(2, Timestamp.valueOf(currentEndTime));
            ps.setInt(3, extraHours);
            ps.setTimestamp(4, Timestamp.valueOf(currentEndTime));

            ResultSet rs = ps.executeQuery();
            return !rs.next(); // true means available

        } catch (SQLException e) {
        	throw new SlotNotAvailableException("Error while checking slot is available for extension "+e.getMessage());
        }
    }

    // Update booking end time
    public void updateBookingEndTime(String bookingId, LocalDateTime newEndTime) throws SlotNotAvailableException {
        String query = "UPDATE ParkingSlotBooking SET endTime = ?, status = 'Extended' WHERE bookingId = ?";
        try (Connection con = DBConnectionManager.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setTimestamp(1, Timestamp.valueOf(newEndTime));
            ps.setString(2, bookingId);
            ps.executeUpdate();

        } catch (SQLException e) {
        	throw new SlotNotAvailableException("Error while updating booking end time "+e.getMessage());
        }
    }

    // Update bill in Billing table
    public void updateBill(String bookingId, double newTotal, LocalDateTime newEndTime) throws SlotNotAvailableException {
        String query = "UPDATE Billing SET totalBill = ?, endTime = ?, billDate = NOW() WHERE bookingId = ?";
        try (Connection con = DBConnectionManager.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, newTotal);
            ps.setTimestamp(2, Timestamp.valueOf(newEndTime));
            ps.setString(3, bookingId);
            ps.executeUpdate();

        } catch (SQLException e) {
        	throw new SlotNotAvailableException("Error while updating bill "+e.getMessage());
        }
    }
    
    public ParkingSlotBooking retrieveBookingRecords(String vehicleId) throws SlotNotAvailableException
    {
    	ParkingSlotBooking p=null;
    	try
    	{
    		String sql="select*from ParkingSlotBooking where vehicleId=?";
    		PreparedStatement ps=con.prepareStatement(sql);
    		ps.setString(1,vehicleId);
    		ResultSet rs=ps.executeQuery();
    		while(rs.next())
    		{
    			String bookingId=rs.getString(1);
    			String slotId=rs.getString(2);
    			String vId=rs.getString(3);
    			LocalDateTime startTime=rs.getTimestamp(4).toLocalDateTime();
    			LocalDateTime endTime=rs.getTimestamp(5).toLocalDateTime();
    			String status=rs.getString(6);
    		    p=new ParkingSlotBooking(bookingId,slotId,vId,startTime,endTime,status);
    		}
    	}
    	catch (SQLException e) {
        	throw new SlotNotAvailableException("Error while retrieving booking records "+e.getMessage());
        }
    	return p;
    }
    
    public double getSlotPriceRecord(ParkingSlotBooking p) throws SlotNotAvailableException
    {
    	double price=0.0;
    	String slotId=p.getSlotId();
    	try
    	{
    		String sql="Select price from parkingSlot where slotId=?";
    		PreparedStatement ps=con.prepareStatement(sql);
    		ps.setString(1,slotId);
    		ResultSet rs=ps.executeQuery();
    		while(rs.next())
    		{
    			price=rs.getDouble("price");
    		}
    	}
    	catch (SQLException e) {
        	throw new SlotNotAvailableException("Error while getting slot price record"+e.getMessage());
        }
    	return price;
    }
    
    public int retrieveBillId(Billing bill) throws SlotNotAvailableException
    {
    	int billId=0;
    	String bookingId=bill.getBookingId();
    	try
    	{
    		String sql="Select billId from billing where bookingId=?";
    		PreparedStatement ps=con.prepareStatement(sql);
    		ps.setString(1,bookingId);
    		ResultSet rs=ps.executeQuery();
    		while(rs.next())
    		{
    			billId=rs.getInt(1);
    		}
    	}
    	catch (SQLException e) {
        	throw new SlotNotAvailableException("Error while retrieving the bill ID "+e.getMessage());
        }
    	return billId;
    }
    
    public Billing getBillDetails(ParkingSlotBooking p) throws SlotNotAvailableException
    {
    	Billing b=null;
    	String bookingId=p.getBookingId();
    	try
    	{
    		String sql="Select*from billing where bookingId=?";
    		PreparedStatement ps=con.prepareStatement(sql);
    		ps.setString(1,bookingId);
    		ResultSet rs=ps.executeQuery();
    		while(rs.next())
    		{
    			int billId=rs.getInt(1);
            	String bookingId1=rs.getString(2);
            	LocalDateTime startTime=rs.getTimestamp(3).toLocalDateTime();
            	LocalDateTime endTime=rs.getTimestamp(4).toLocalDateTime();
            	double totalBill=rs.getDouble(5);
            	LocalDateTime billDate=rs.getTimestamp(6).toLocalDateTime();
            	String billStatus=rs.getString(7);
            	b=new Billing(billId,bookingId1,startTime,endTime,totalBill,billDate,billStatus);
    		}
    	}
    	catch (SQLException e) {
        	throw new SlotNotAvailableException("Error while retrieving bill details"+e.getMessage());
        }
    	return b;
    }
    
    public  String getBookIdByBillId(int billId) throws SlotNotAvailableException
	{
    	String bookingsId=null;
		try
    	{
    		String sql="Select bookingId from billing where billId=?";
    		PreparedStatement ps=con.prepareStatement(sql);
    		ps.setInt(1,billId);
    		ResultSet rs=ps.executeQuery();
    		while(rs.next())
    		{
    			bookingsId=rs.getString("bookingId");
    		}
    	}
		catch (SQLException e) {
        	throw new SlotNotAvailableException("Error while retrieving book id by bill id "+e.getMessage());
        }
		return bookingsId;
	}
    
    public ParkingSlotBooking getBookingDetails(int billId) throws SlotNotAvailableException
    {
    	ParkingSlotBooking p=null;
    	String bookingId=getBookIdByBillId(billId);
    	try
    	{
    		String sql="select*from ParkingSlotBooking where bookingId=?";
    		PreparedStatement ps=con.prepareStatement(sql);
    		ps.setString(1,bookingId);
    		ResultSet rs=ps.executeQuery();
    		while(rs.next())
    		{
    			String bookingsId=rs.getString(1);
    			String slotId=rs.getString(2);
    			String vId=rs.getString(3);
    			LocalDateTime startTime=rs.getTimestamp(4).toLocalDateTime();
    			LocalDateTime endTime=rs.getTimestamp(5).toLocalDateTime();
    			String status=rs.getString(6);
    		    p=new ParkingSlotBooking(bookingsId,slotId,vId,startTime,endTime,status);
    		}
    	}
    	catch (SQLException e) {
        	throw new SlotNotAvailableException("Error while retrieving book details "+e.getMessage());
        }
    	return p;
    }
    
    public void updateBillAmountRecord(double billAmount,int billId) throws SlotNotAvailableException
    {
    	try
    	{
    		String sql="Update billing set totalBill=? where billId=?";
    		PreparedStatement ps=con.prepareStatement(sql);
    		ps.setDouble(1,billAmount);
    		ps.setInt(2,billId);
    		int r=ps.executeUpdate();
    	}
    	catch (SQLException e) {
        	throw new SlotNotAvailableException("Error while updating bill amount record "+e.getMessage());
        }
    }
    
    public boolean updateBillStatusRecord(int billId) throws SlotNotAvailableException
    {
    	boolean flag=false;
    	try
    	{
    		String sql="update billing set billingStatus=\"Paid\";";
    		PreparedStatement ps=con.prepareStatement(sql);
    		int row=ps.executeUpdate();
    		if(row>0)
    		{
    			flag=true;
    		}
    	}
    	catch (SQLException e) {
        	throw new SlotNotAvailableException("Error while updating bill status record "+e.getMessage());
        }
    	return flag;
    }
    
    public boolean alreadyPaidCheck(int billId) throws SlotNotAvailableException
    {
    	boolean flag=false;
    	try
    	{
    		String sql="Select billingStatus from billing where billId=?";
    		PreparedStatement ps=con.prepareStatement(sql);
    		ps.setInt(1,billId);
    		ResultSet rs=ps.executeQuery();
    		if(rs.next())
    		{
    			String billStatus=rs.getString("billingStatus");
    			if(billStatus.equalsIgnoreCase("paid"))
    			{
    				flag=true;
    			}
    		}
    	}
    	catch (SQLException e) {
        	throw new SlotNotAvailableException("Error while checking already paid "+e.getMessage());
        }
    	return flag;
    }
    
    
}