import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AttendanceManager {
    // Simulating a database for Employees and Attendance Records
    private final Map<Integer, Employee> employees = new HashMap<>();
    private final List<AttendanceRecord> records = new ArrayList<>();

    public AttendanceManager() {
        // Sample Data
        employees.put(101, new Employee(101, "Alice Johnson", "HR"));
        employees.put(102, new Employee(102, "Bob Smith", "Sales"));
        employees.put(103, new Employee(103, "Charlie Brown", "Sales"));
        
        // Sample Attendance Records
        records.add(new AttendanceRecord(101, 
            LocalDateTime.of(2025, 10, 5, 8, 55), // Check-in: 8:55 AM
            LocalDateTime.of(2025, 10, 5, 17, 0))); // Check-out: 5:00 PM
        records.add(new AttendanceRecord(102, 
            LocalDateTime.of(2025, 10, 5, 9, 15))); // Check-in: 9:15 AM (LATE)
        records.add(new AttendanceRecord(103, 
            LocalDateTime.of(2025, 10, 5, 8, 45), 
            LocalDateTime.of(2025, 10, 5, 17, 30)));
    }

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees.values());
    }

    public void addAttendanceRecord(AttendanceRecord record) {
        records.add(record);
    }

    // **CORE FUNCTIONALITY FOR AI QUERYING**
    
    /**
     * Filters attendance records based on department and a specific time check.
     * @param department The target department (e.g., "Sales").
     * @param isLateCheck True to find late records (e.g., check-in after 9:00 AM).
     * @return List of AttendanceRecords matching the criteria.
     */
    public List<AttendanceRecord> getFilteredRecords(String department, boolean isLateCheck) {
        final int LATE_HOUR = 9;
        final int LATE_MINUTE = 0;

        return records.stream()
            .filter(record -> {
                Employee emp = employees.get(record.getEmployeeId());
                // 1. Filter by Department
                if (emp == null || !emp.getDepartment().equalsIgnoreCase(department)) {
                    return false;
                }
                
                // 2. Filter by Late Check
                if (isLateCheck) {
                    LocalDateTime checkIn = record.getCheckInTime();
                    // Check if check-in is after the standard start time (e.g., 9:00 AM)
                    return checkIn.getHour() > LATE_HOUR || 
                           (checkIn.getHour() == LATE_HOUR && checkIn.getMinute() > LATE_MINUTE);
                }
                
                return true; // Return all records for the department if not checking for late
            })
            .collect(Collectors.toList());
    }
}