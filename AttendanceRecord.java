import java.time.LocalDateTime;

public class AttendanceRecord {
    private final int employeeId;
    private final LocalDateTime checkInTime;
    private final LocalDateTime checkOutTime; // Nullable if still checked in

    // Constructor for a complete record (check-in and check-out)
    public AttendanceRecord(int employeeId, LocalDateTime checkInTime, LocalDateTime checkOutTime) {
        this.employeeId = employeeId;
        this.checkInTime = checkInTime;
        this.checkOutTime = checkOutTime;
    }

    // Constructor for initial check-in
    public AttendanceRecord(int employeeId, LocalDateTime checkInTime) {
        this.employeeId = employeeId;
        this.checkInTime = checkInTime;
        this.checkOutTime = null; // Still checked in
    }

    // Getters
    public int getEmployeeId() {
        return employeeId;
    }

    public LocalDateTime getCheckInTime() {
        return checkInTime;
    }

    public LocalDateTime getCheckOutTime() {
        return checkOutTime;
    }

    @Override
    public String toString() {
        return "Emp ID: " + employeeId + 
               ", Check-In: " + checkInTime.toLocalTime() + 
               ", Date: " + checkInTime.toLocalDate() +
               (checkOutTime != null ? ", Check-Out: " + checkOutTime.toLocalTime() : ", Status: Checked In");
    }
}
