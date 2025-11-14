package com.service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.exception.SlotNotAvailableException;
import com.management.BillingManagement;
import com.model.*;
import com.util.ApplicationUtil;
@SuppressWarnings("unused")
public class BillingService {

    private static BillingManagement billingManagement = new BillingManagement();
    //Generate the Bill
    public boolean generateBill(ParkingSlotBooking booking) throws SlotNotAvailableException {
        int billId=0;
        String bookingId = booking.getBookingId();
        LocalDateTime startTime = booking.getStartTime();
        LocalDateTime endTime = booking.getEndTime();
        double totalCost = 0.0;
        LocalDateTime billDate = LocalDateTime.now();
        String billStatus="Unpaid";

        Billing bill = new Billing(billId, bookingId, startTime, endTime, totalCost, billDate,billStatus);
        boolean flag=billingManagement.insertBillRecord(bill);
        return flag;
    }

    public Billing retrieveBillDetails(ParkingSlotBooking pb) throws SlotNotAvailableException
    {
    	Billing b=billingManagement.getBillDetails(pb);
    	return b;
    }
    public int giveBillId(Billing bill) throws SlotNotAvailableException
    {
    	int billId=billingManagement.retrieveBillId(bill);
    	return billId;
    }
 // Extend booking + update bill
    public static double getSlotPrice(ParkingSlotBooking p) throws SlotNotAvailableException
    {
    	double price=billingManagement.getSlotPriceRecord(p);
    	return price;
    }
    
    public static double calculateTotalCharges(int billId) throws SlotNotAvailableException {
        ParkingSlotBooking booking = billingManagement.getBookingDetails(billId);
        if (booking == null) {
            return 0.0;
        }
        double baseRate = billingManagement.getSlotPriceRecord(booking);
        LocalDateTime start = booking.getStartTime();
        LocalDateTime end = booking.getEndTime();
        long totalHours = Duration.between(start, end).toHours();
        if (totalHours == 0) 
        {
        	totalHours = 1;
        }
        long allowedHours = 1;
        double totalCost=baseRate * allowedHours;
        Billing bill = billingManagement.getBillByBillId(billId);
        if (bill != null) {
            LocalDateTime endTime = booking.getEndTime();
            LocalDateTime billDate = bill.getBillDate();
            if (billDate.isAfter(endTime)) {
                Duration delay = Duration.between(endTime, billDate);
                long minutes = delay.toMinutes();
                long halfHours = (minutes / 30) + ((minutes % 30 == 0) ? 0 : 1);
                double delayCharge = halfHours * 10;
                totalCost += delayCharge;
            } else {
            }
        }
        billingManagement.updateBill(booking.getBookingId(), totalCost, booking.getEndTime());
        return totalCost;
    }
       // Retrieve all bill records
    public List<Billing> getAllBills() throws SlotNotAvailableException {
        return billingManagement.retrieveAllBills();
    }

    // Retrieve bill by booking ID
    public Billing getBillByBillId(int billId) throws SlotNotAvailableException {
        return billingManagement.getBillByBillId(billId);
    }
    
    public ParkingSlotBooking retrieveBookingDetails(String vehicleId) throws SlotNotAvailableException
    {
    	ParkingSlotBooking p=billingManagement.retrieveBookingRecords(vehicleId);
    	return p;
    }
    
    public void updateBillAmount(double billAmount,int billId) throws SlotNotAvailableException
    {
    	billingManagement.updateBillAmountRecord(billAmount,billId);
    }
    
    public boolean updateBillStatus(int billId) throws SlotNotAvailableException
    {
    	boolean flag=billingManagement.updateBillStatusRecord(billId);
    	return flag;
    }
    
    public boolean alreadyPaid(int billId) throws SlotNotAvailableException
    {
    	boolean flag=billingManagement.alreadyPaidCheck(billId);
    	return flag;
    }
    
}