package QuanLyKhachSan;

import java.time.*;

public class StandardBooking extends Booking {
	public StandardBooking(String customerName, String roomCode,LocalDate checkInDate, LocalDate checkOutDate,double pricePerDay) {
		
	}
	public double calculateTotalPrice() {
		return getStayDays() * pricePerDay;
	}
}
