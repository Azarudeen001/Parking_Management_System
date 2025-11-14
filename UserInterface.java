package com.client;

import java.util.*;
import com.exception.SlotNotAvailableException;
import com.model.*;
import com.service.*;
import com.util.ApplicationUtil;
public class UserInterface {

    static VehicleService vehicleService = new VehicleService();
    static ParkingSlotBookingService bookingService = new ParkingSlotBookingService();
    static ParkingSlotService slotService = new ParkingSlotService();
    static ApplicationUtil au = new ApplicationUtil();
    static BillingService billingService = new BillingService();
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args)  {
        int choice = 0;
        do {
            System.out.println("\n=== Welcome to Parking Management System ===");
            System.out.println("1. Vehicle Related Services");
            System.out.println("2. Parking Slot Related Services");
            System.out.println("3. Parking Slot Booking Related Services");
            System.out.println("4. Billing Related Services");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    vehicleRelatedMenu();
                    break;
                case 2:
                    parkingSlotRelatedMenu();
                    break;
                case 3:
                	parkingSlotBookingRelatedMenu();
                    break;
                case 4:
				try {
					billingRelatedMenu();
				} catch (SlotNotAvailableException e) {
					System.out.println(e.getMessage());
				}
                    break;
                case 5:
                    System.out.println("Thank You For Using Parking Management System!");
                    break;
                default:
                    System.out.println("Invalid Choice. Please Try Again.");
            }
        } while (choice != 5);
    }

    // ================== VEHICLE MENU ==================
    private static void vehicleRelatedMenu() {
        int choice = 0;
        do {
            System.out.println("\n--- Vehicle Related Services ---");
            System.out.println("1. Add Vehicle Details");
            System.out.println("2. Delete Vehicle Details");
            System.out.println("3. View Vehicle by ID");
            System.out.println("4. View Vehicle by Type");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter number of Vehicle Details to add: ");
                    int num = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter Vehicle Details (LicenseNumber,VehicleType):");
                    String[] arr =  new String[num];
                    for (int i = 0; i < arr.length; i++) arr[i] = sc.nextLine();
                    Vehicle[] vi = au.parseDetailsVehicle(arr);
                    List<Vehicle> vlist = vehicleService.addVehicle(vi);
				try {
					if (vehicleService.addVehicleRecords(vlist))
                    {
                    	System.out.println("✅ Vehicle Details added successfully.");
                        //System.out.println("Your Vehicle Id is "+vlist.get(0))
                        printVehicleTable(vlist);
                    }
                    else
                        System.out.println("❌ Vehicle Details not added.");
				} catch (SlotNotAvailableException e) {
					// TODO Auto-generated catch block
					System.out.println(e.getMessage());
				}
                    break;

                case 2:
                    System.out.print("Enter Vehicle ID to delete: ");
                    String id = sc.nextLine();
                    try
                    {
      	                if (vehicleService.deleteVehicleRecords(id))
                            System.out.println("✅ Record deleted successfully.");
                        else
                            System.out.println("❌ Record not deleted.");
                    }
                    catch(Exception e)
                    {
                    	System.out.println(e.getMessage());
                    }
                    break;

                case 3:
                    System.out.print("Enter Vehicle ID to view: ");
                    String idd = sc.nextLine();
				List<Vehicle> alist;
				try {
					alist = vehicleService.retrieveVehicleById(idd);
					 printVehicleTable(alist);
				} catch (SlotNotAvailableException e) {
					// TODO Auto-generated catch block
					System.out.println(e.getMessage());
				}
                   
                    break;

                case 4:
                    System.out.print("Enter Vehicle Type to view: ");
                    String type = sc.nextLine();
				List<Vehicle> aslist;
				try {
					aslist = vehicleService.retrieveVehicleByType(type);
					printVehicleTable(aslist);
				} catch (SlotNotAvailableException e) {
					// TODO Auto-generated catch block
					System.out.println(e.getMessage());
				}
                    
                    break;

                case 5:
                    System.out.println("Back to Main Menu");
                    break;

                default:
                    System.out.println("Invalid Option");
            }
        } while (choice != 5);
    }

    // ================== SLOT MENU ==================
    private static void parkingSlotRelatedMenu() {
        int choices = 0;
        do {
            System.out.println("\n--- Parking Slot Related Services ---");
            System.out.println("1. Add Slot Details");
            System.out.println("2. Show All Slot Details");
            System.out.println("3. Delete Slot Details");
            System.out.println("4. Back to Main Menu");
            System.out.print("Enter your choice: ");
            choices = sc.nextInt();
            sc.nextLine();

            switch (choices) {
                case 1:
                    System.out.print("Enter number of Slot Details to add: ");
                    int num = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter Slot Details (Location,Status(True-Available/False-Not Available),Price):");
                    String[] arr = new String[num];
                    for (int i = 0; i < arr.length; i++) arr[i] = sc.nextLine();
				ParkingSlot[] p;
				try {
					p = au.parseDetailsofSlot(arr);
					 List<ParkingSlot> list = slotService.addParkingSlot(p);
	                    if (slotService.addParkingSlotRecords(list))
	                        System.out.println("✅ Slot Details added successfully.");
	                    else
	                        System.out.println("❌ Slot Details not added.");
				} catch (SlotNotAvailableException e) {
					// TODO Auto-generated catch block
					System.out.println(e.getMessage());
				}
                   
                    break;

                case 2:
                    List<ParkingSlot> slots = slotService.retrieveParkingSlot();
                    printSlotTable(slots);
                    break;

                case 3:
                    System.out.print("Enter Slot ID to delete: ");
                    String id = sc.nextLine();
                    try
                    {
                    	if (slotService.deleteParkingSlotRecords(id))
                            System.out.println("✅ Slot deleted successfully.");
                        else
                            System.out.println("❌ Slot not deleted.");
                    }
                    catch(Exception e)
                    {
                    	System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    System.out.println("Back to Main Menu");
                    break;

                default:
                    System.out.println("Invalid Option");
            }
        } while (choices != 4);
    }

    // ================== BOOKING MENU ==================
    @SuppressWarnings("unused")
	private static void parkingSlotBookingRelatedMenu()  {
        int choice = 0;
        do {
            System.out.println("\n--- Parking Slot Booking Related Services ---");
            System.out.println("1. Create Parking Booking");
            System.out.println("2. Check Booking Status");
            System.out.println("3. View All Parking Bookings");
            System.out.println("4. Cancel Parking Booking");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    try {
                        List<ParkingSlot> available = slotService.showAvailableSlots();
                        System.out.print("Enter Vehicle ID: ");
                        String vehicleId = sc.nextLine();
                        boolean idcheck = vehicleService.idExistsCheck(vehicleId);
                        if (idcheck) {
                        	boolean alreadyParking = bookingService.idAlreadyParking(vehicleId);
                        	if(alreadyParking) {
                                System.out.println("❌ Vehicle already parked in a slot.");
                                break;
                            }
                        	System.out.println("Your VehicleId Is Valid Continue Your Slot Booking");
                            System.out.println("Enter Booking Time (startTime(YYYY-MM-dd HH:mm),endTime(YYYY-MM-dd HH:mm)):");
                            String details = sc.nextLine();
                            ParkingSlotBooking p = bookingService.addParkingSlotBooking(vehicleId, details);
                            if (bookingService.addParkingSlotBookingRecords(p)) {
                                System.out.println("✅ Booking added successfully. Booking ID: " + p.getBookingId()+" And your slot is "+p.getSlotId());
                                slotService.updateParkingSlotRecords(p.getSlotId(), false);
                            } else {
                                System.out.println("❌ Booking not added.");
                            }
                        } else {
                            System.out.println("❌ Invalid Vehicle ID. Please add your vehicle first.");
                        }
                    } catch (SlotNotAvailableException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 2:
                    System.out.print("Enter Booking ID to check status: ");
                    String Id = sc.nextLine();
				String status;
				try {
					status = bookingService.viewBookingStatusRecords(Id);
					if(status==null)
                    {
                    	System.out.println("No Booking Available For This BookingId");
                    	break;
                    }
                    System.out.println("Booking Status: " + status);
				} catch (SlotNotAvailableException e) {
					// TODO Auto-generated catch block
					System.out.println(e.getMessage());
				}
                    
                    break;

                case 3:
				List<ParkingSlotBooking> slots;
				try {
					slots = bookingService.showAllParkingBooking();
					printBookingTable(slots);
				} catch (SlotNotAvailableException e) {
					// TODO Auto-generated catch block
					System.out.println(e.getMessage());
				}
                    
                    break;

                case 4:
                    System.out.print("Enter Booking ID to cancel: ");
                    String bid = sc.nextLine();
				try {
					if (bookingService.cancelParkingBookingRecords(bid)) {
                        System.out.println("✅ Booking canceled successfully.");
                        bookingService.updateSlotStatus(bid);
                        bookingService.deletebookingdetails();
                    } else {
                        System.out.println("❌ Booking not canceled.");
                    }
				} catch (SlotNotAvailableException e) {
					// TODO Auto-generated catch block
					System.out.println(e.getMessage());
				}
                    break;

                case 5:
                    System.out.println("Back to Main Menu");
                    break;

                default:
                    System.out.println("Invalid Option");
            }
        } while (choice != 5);
    }

    // ================== BILLING MENU ==================
    @SuppressWarnings("static-access")
	private static void billingRelatedMenu() throws SlotNotAvailableException {
        int choice = 0;
        do {
            System.out.println("\n--- Billing Related Services ---");
            System.out.println("1. Generate Bill ID");
            System.out.println("2. Calculate Bill Amount");
            System.out.println("3. Make Payment");
            System.out.println("4. Retrieve Bill By BillId");
            System.out.println("5. View All Bill Details");
            System.out.println("6. Back to Main Menu");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Vehicle ID: ");
                    String vid = sc.nextLine();
                    ParkingSlotBooking details = billingService.retrieveBookingDetails(vid);
                    if (details == null) {
                        System.out.println("❌ No vehicle found for given ID.");
                    } else {
                        System.out.println("Parking Details:");
                        printBookingTable(Arrays.asList(details));
                        if (details.getStatus().equalsIgnoreCase("Confirmed")) {
                            if (billingService.generateBill(details)) {
                                Billing b = billingService.retrieveBillDetails(details);
                                int billId = billingService.giveBillId(b);
                                System.out.println("✅ Bill Generated Successfully! Bill ID: " + billId);
                            } else {
                                System.out.println("❌ Bill Generation Failed.");
                            }
                        } else {
                            System.out.println("❌ Booking was canceled. Bill cannot be generated.");
                        }
                    }
                    break;

                case 2:
                    System.out.print("Enter Bill ID: ");
                    int bid = sc.nextInt();
                    double amount = billingService.calculateTotalCharges(bid);
                    System.out.println("Total Bill Amount: ₹" + amount);
                    billingService.updateBillAmount(amount, bid);
                    break;
                    
                case 3:
                	System.out.println("Enter Bill ID:");
                	int billing=sc.nextInt();
                	sc.nextLine();
                	Billing bg=billingService.getBillByBillId(billing);
                	boolean flag=billingService.alreadyPaid(billing);
                	if(flag)
                	{
                		System.out.println("You Already Paid");
                		break;
                	}
                	System.out.println("Your Bill Amount Was "+bg.getTotalBill());
                	System.out.println("You Want To Pay(Yes/No)");
                	String payChoice=sc.nextLine();
                	if(payChoice.equalsIgnoreCase("yes"))
                	{
                		boolean flags=billingService.updateBillStatus(billing);
                        if(flags==true)
                        {
                        	System.out.println("Payment Completed.Thank You");
                        	bookingService.updateSlotStatus(bg.getBookingId());
                        	bookingService.updateBookingStatus();
                        }
                	}
                	else
                	{
                		System.out.println("Payment Incompleted.Thank You");
                	}
                	break;

                case 4:
                    System.out.print("Enter Bill ID: ");
                    int billId = sc.nextInt();
                    Billing b = billingService.getBillByBillId(billId);
                    printBillTable(Arrays.asList(b));
                    break;

                case 5:
                    List<Billing> bills = billingService.getAllBills();
                    printBillTable(bills);
                    break;

                case 6:
                    System.out.println("Back to Main Menu");
                    break;

                default:
                    System.out.println("Invalid Option");
            }
        } while (choice != 6);
    }

    // ================== TABLE DISPLAY HELPERS ==================

    private static void printVehicleTable(List<Vehicle> list) {
        if (list.isEmpty()) {
            System.out.println("No Vehicle Records Found");
            return;
        }
        System.out.println("+------------+-----------------+-----------------+");
        System.out.printf("| %-10s | %-15s | %-15s |%n", "VehicleID", "LicenseNumber", "VehicleType");
        System.out.println("+------------+-----------------+-----------------+");
        for (Vehicle v : list) {
            System.out.printf("| %-10s | %-15s | %-15s |%n",
                    v.getVehicleId(), v.getLicenseNumber(), v.getVehicleType());
        }
        System.out.println("+------------+-----------------+-----------------+");
    }

    private static void printSlotTable(List<ParkingSlot> list) {
        if (list == null || list.isEmpty()) {
            System.out.println("No Slot Records Found");
            return;
        }
        System.out.println("+----------+-----------------+------------+------------+");
        System.out.printf("| %-8s | %-15s | %-10s | %-10s |%n",
                "SlotID", "Location", "Status", "Price");
        System.out.println("+----------+-----------------+------------+------------+");
        for (ParkingSlot s : list) {
            System.out.printf("| %-8s | %-15s | %-10s | %-10.2f |%n",
                    s.getSlotId(), s.getLocation(), s.getIsAvailable(), s.getPrice());
        }
        System.out.println("+----------+-----------------+------------+------------+");
    }

    private static void printBookingTable(List<ParkingSlotBooking> list) {
        if (list == null || list.isEmpty()) {
            System.out.println("No Booking Records Found");
            return;
        }
        System.out.println("+------------+----------+------------+---------------------+---------------------+---------------+");
        System.out.printf("| %-10s | %-8s | %-10s | %-19s | %-19s | %-13s |%n",
                "BookingID", "SlotID", "VehicleID", "StartTime", "EndTime", "Status");
        System.out.println("+------------+----------+------------+---------------------+---------------------+---------------+");
        for (ParkingSlotBooking b : list) {
            System.out.printf("| %-10s | %-8s | %-10s | %-19s | %-19s | %-13s |%n",
                    b.getBookingId(), b.getSlotId(), b.getVehicleId(),
                    b.getStartTime(), b.getEndTime(), b.getStatus());
        }
        System.out.println("+------------+----------+------------+---------------------+---------------------+---------------+");
    }

    private static void printBillTable(List<Billing> list) {
        if (list == null || list.isEmpty()) {
            System.out.println("No Bill Records Found");
            return;
        }
        System.out.println("+----------+------------+---------------------+---------------------+---------------+---------------------+---------------+");
        System.out.printf("| %-8s | %-10s | %-19s | %-19s | %-13s | %-19s | %-13s | %n",
                "BillID", "BookingID", "StartTime", "EndTime", "TotalAmount", "BillDate","BillingStatus");
        System.out.println("+----------+------------+---------------------+---------------------+---------------+---------------------+---------------+");
        for (Billing b : list) {
            System.out.printf("| %-8d | %-10s | %-19s | %-19s | %-13.2f | %-19s | %-13s |%n",
                    b.getBillId(),
                    b.getBookingId(),
                    b.getStartTime(),
                    b.getEndTime(),
                    b.getTotalBill(),
                    b.getBillDate(),
                    b.getBillStatus());
        }
        System.out.println("+----------+------------+---------------------+---------------------+---------------+---------------------+---------------+");
    }
}