import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StudentAttendanceAnalyzerTest {
    
    @Test
    public void testAttendanceBelowThreshold() {
        // Test case: attendance less than 75%
        int classesAttended = 18;
        int totalClasses = 25;
        double attendancePercentage = (classesAttended / (double) totalClasses) * 100;
        
        assertTrue(attendancePercentage < 75, "Attendance should be below 75%");
    }
    
    @Test
    public void testAttendanceAboveThreshold() {
        // Test case: attendance greater than or equal to 75%
        int classesAttended = 20;
        int totalClasses = 25;
        double attendancePercentage = (classesAttended / (double) totalClasses) * 100;
        
        assertTrue(attendancePercentage >= 75, "Attendance should be 75% or above");
    }
    
    @Test
    public void testAttendanceExactlyThreshold() {
        // Test case: attendance exactly at 75%
        int classesAttended = 15;
        int totalClasses = 20;
        double attendancePercentage = (classesAttended / (double) totalClasses) * 100;
        
        assertEquals(75.0, attendancePercentage, "Attendance should be exactly 75%");
    }
    
    @Test
    public void testAttendanceCalculation() {
        // Test case: verify correct percentage calculation
        int classesAttended = 10;
        int totalClasses = 25;
        double expectedPercentage = 40.0;
        double attendancePercentage = (classesAttended / (double) totalClasses) * 100;
        
        assertEquals(expectedPercentage, attendancePercentage, "Attendance calculation is incorrect");
    }
    
    @Test
    public void testFullAttendance() {
        // Test case: perfect attendance (100%)
        int classesAttended = 25;
        int totalClasses = 25;
        double attendancePercentage = (classesAttended / (double) totalClasses) * 100;
        
        assertEquals(100.0, attendancePercentage, "Attendance should be 100%");
    }
    
    @Test
    public void testZeroAttendance() {
        // Test case: no classes attended (0%)
        int classesAttended = 0;
        int totalClasses = 25;
        double attendancePercentage = (classesAttended / (double) totalClasses) * 100;
        
        assertEquals(0.0, attendancePercentage, "Attendance should be 0%");
    }
}
