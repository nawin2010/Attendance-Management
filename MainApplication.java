public class MainApplication {
    public static void main(String[] args) {
        // 1. Initialize the Core Attendance System
        AttendanceManager manager = new AttendanceManager();
        
        // 2. Initialize the AI Reporter/Interface
        AIAttendanceReporter aiReporter = new AIAttendanceReporter(manager);

        // --- Execute Prompts ---

        System.out.println("--- Prompt 1: List all employees ---");
        String result1 = aiReporter.processPrompt("Can you list all employees in the system?");
        System.out.println(result1);
        System.out.println("\n" + "-".repeat(50) + "\n");

        System.out.println("--- Prompt 2: Query attendance data (LATE check) ---");
        String result2 = aiReporter.processPrompt("Which Sales team members were late yesterday morning?");
        System.out.println(result2);
    }
}