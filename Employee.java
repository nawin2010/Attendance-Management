public class Employee {
    private final int employeeId;
    private final String name;
    private final String department;

    // Constructor
    public Employee(int employeeId, String name, String department) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
    }

    // Getters
    public int getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String toString() {
        return "ID: " + employeeId + ", Name: " + name + ", Dept: " + department;
    }
}