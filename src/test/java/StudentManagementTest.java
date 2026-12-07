import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StudentManagementTest {
    @Test
    public void testPass() {
        assertEquals("PASS", StudentManagement.getStudentResult(75));
    }
    @Test
    public void testFail() {
        assertEquals("FAIL", StudentManagement.getStudentResult(30));
    }
}