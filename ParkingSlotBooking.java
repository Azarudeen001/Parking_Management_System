package com.model;


import java.time.*;

public class ParkingSlotBooking {
		private String bookingId;
		private String slotId;
		private String vehicleId;
		private LocalDateTime startTime;
		private LocalDateTime endTime;
		private String status;
		public ParkingSlotBooking(String bookingId, String slotId, String vehicleId,LocalDateTime startTime,LocalDateTime endTime,
				String status) {
			super();
			this.bookingId = bookingId;
			this.slotId = slotId;
			this.vehicleId = vehicleId;
			this.startTime = startTime;
			this.endTime = endTime;
			this.status = status;
		}
		public String getBookingId() {
			return bookingId;
		}
		public void setBookingId(String bookingId) {
			this.bookingId = bookingId;
		}
		public String getSlotId() {
			return slotId;
		}
		public void setSlotId(String slotId) {
			this.slotId = slotId;
		}
		public String getVehicleId() {
			return vehicleId;
		}
		public void setVehicleId(String vehicleId) {
			this.vehicleId = vehicleId;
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
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
		@Override
		public String toString() {
			return "ParkingSlotBooking [bookingId=" + bookingId + ", slotId=" + slotId + ", vehicleId=" + vehicleId
					+ ", startTime=" + startTime + ", endTime=" + endTime + ", status=" + status + "]";
		}
}
