public class StudentAttendanceAnalyzer {
    
    public static void main(String[] args) {
        // Example student data
        String studentName = "John Doe";
        int classesAttended = 18;
        int totalClasses = 25;
        
        // Calculate attendance percentage
        double attendancePercentage = (classesAttended / (double) totalClasses) * 100;
        
        // Display student information
        System.out.println("Student's Name: " + studentName);
        System.out.println("No of Classes Attended: " + classesAttended);
        System.out.println("Total Classes in this semester: " + totalClasses);
        System.out.println("Attendance Percentage: " + String.format("%.2f", attendancePercentage) + "%");
        System.out.println();
        
        // Check attendance and display warning if needed
        if (attendancePercentage < 75) {
            System.out.println("⚠️  WARNING: Attendance is below 75%!");
            System.out.println("Please improve your attendance to avoid academic consequences.");
        } else {
            System.out.println("✓ Good attendance! Keep it up.");
        }
    }
}
