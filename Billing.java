package com.model;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
@SuppressWarnings("unused")
public class Billing {
	private int billId;
	private String bookingId;
	private LocalDateTime startTime;
	private LocalDateTime endTime;
	private double totalBill;
	private LocalDateTime billDate;
	private String billStatus;
	public Billing() {
		// TODO Auto-generated constructor stub
	}	
	public Billing(int billId, String bookingId, LocalDateTime startTime, LocalDateTime endTime, double totalBill,LocalDateTime billDate,String billStatus) {
		super();
		this.billId = billId;
		this.bookingId = bookingId;
		this.startTime = startTime;
		this.endTime = endTime;
		this.totalBill = totalBill;
		this.billDate = billDate;
		this.billStatus=billStatus;
	}
	public int getBillId() {
		return billId;
	}
	public void setBillId(int billId) {
		this.billId = billId;
	}
	public String getBookingId() {
		return bookingId;
	}
	public void setBookingId(String bookingId) {
		this.bookingId = bookingId;
	}
	public LocalDateTime getStartTime() {
		return startTime;
	}
	public void setStartTime(LocalDateTime startTime) {
		this.startTime = startTime;
	}
	public LocalDateTime getEndTime() {
		return endTime;
	}
	public void setEndTime(LocalDateTime endTime) {
		this.endTime = endTime;
	}
	public double getTotalBill() {
		return totalBill;
	}
	public void setTotalBill(double totalBill) {
		this.totalBill = totalBill;
	}
	public LocalDateTime  getBillDate() {
		return billDate;
	}
	public void setBillDate(LocalDateTime billDate) {
		this.billDate = billDate;
	}
    public String getBillStatus()
    {
    	return billStatus;
    }
	public void setBillStatus(String billStatus)
	{
		this.billStatus=billStatus;
	}
	@Override
	public String toString() {
		return "Billing [billId=" + billId + ", bookingId=" + bookingId + ", startTime=" + startTime + ", endTime="
				+ endTime + ", totalBill=" + totalBill + ", billDate=" + billDate + ", billStatus=" + billStatus + "]";
	}
	
	
}
