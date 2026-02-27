package QuanLyKhachSan;
import java.util.*;
import java.time.*;

public abstract class Booking {
	protected static int AutoId = 1;
	protected String bookingId;
	protected String customerName;
	protected String roomCode;
	protected LocalDate checkInDate;
	protected LocalDate checkOutDate;
	protected double pricePerDay;

	public Booking() {
		this.bookingId = String.format("E%03d", AutoId++);
	}

	public int getStayDays() {
		return checkInDate.getDayOfMonth() - checkOutDate.getDayOfMonth();
	}

	public boolean isVAlid() {
		return checkOutDate.isAfter(checkInDate);
	}

	public boolean isUpcoming() {
		return checkInDate.isAfter(LocalDate.now());
	}

	public boolean isOngoing() {
		LocalDate today = LocalDate.now();
		if (today.isAfter(checkInDate) && today.isBefore(checkOutDate)) {
			return true;
		}
		return false;
	}

	public boolean isFinished() {
		return LocalDate.now().isAfter(checkOutDate);
	}

	public void output() {
		System.out.println("ID: " + bookingId);
		System.out.println("Khách: " + customerName);
		System.out.println("Phòng: " + roomCode);
		System.out.println("Nhận phòng: " + checkInDate);
		System.out.println("Trả phòng: " + checkOutDate);
		System.out.println("Số ngày ở: " + getStayDays());
		System.out.println("Tổng tiền: " + calculateTotalPrice());
	}
	public abstract double calculateTotalPrice();
}
