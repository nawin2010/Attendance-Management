import java.util.List;
import java.util.stream.Collectors;public class AIAttendanceReporter {
    private final AttendanceManager manager;

    public AIAttendanceReporter(AttendanceManager manager) {
        this.manager = manager;
    }

    /**
     * Simulates the AI processing a natural language prompt.
     * In a real system, this would involve a call to an LLM API.
     * @param prompt The natural language request from the user.
     * @return A natural language summary of the result.
     */
    public String processPrompt(String prompt) {
        System.out.println("AI received prompt: \"" + prompt + "\"");

        // *** STEP 1: NATURAL LANGUAGE PROCESSING (Simulated) ***
        // A real AI would parse the prompt to extract key parameters (Action, Target, Condition).
        
        String action = "FILTER"; 
        String targetDepartment = null;
        boolean isLateQuery = false;

        if (prompt.toLowerCase().contains("late") && prompt.toLowerCase().contains("sales")) {
            targetDepartment = "Sales";
            isLateQuery = true;
        } else if (prompt.toLowerCase().contains("all employees")) {
            action = "LIST_ALL";
        } else {
            return "Sorry, I can only process queries about 'late Sales employees' or 'all employees' right now.";
        }

        // *** STEP 2: DATA QUERY EXECUTION ***
        
        if (action.equals("LIST_ALL")) {
            List<Employee> employees = manager.getAllEmployees();
            return "Found " + employees.size() + " employees:\n" + employees.stream()
                .map(Employee::toString)
                .collect(Collectors.joining("\n"));

        } else if (action.equals("FILTER")) {
            List<AttendanceRecord> lateRecords = manager.getFilteredRecords(targetDepartment, isLateQuery);

            // *** STEP 3: RESULT GENERATION ***
            if (lateRecords.isEmpty()) {
                return String.format("The AI found no late attendance records for the %s department.", targetDepartment);
            } else {
                long distinctLateEmployees = lateRecords.stream()
                    .map(AttendanceRecord::getEmployeeId)
                    .distinct()
                    .count();
                
                return String.format(
                    "The AI found %d late check-ins involving %d distinct employee(s) in the %s department.\nDetails:\n%s",
                    lateRecords.size(), 
                    distinctLateEmployees,
                    targetDepartment,
                    lateRecords.stream().map(AttendanceRecord::toString).collect(Collectors.joining("\n"))
                );
            }
        }
        
        return "An internal error occurred during processing.";
    }
}
