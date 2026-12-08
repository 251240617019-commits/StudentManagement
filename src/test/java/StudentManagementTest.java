import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class StudentManagementTest {

    @Test
    public void testPass() {
        assertEquals("Pass", StudentManagement.getStudentResult(80));
    }

    @Test
    public void testFail() {
        assertEquals("Fail", StudentManagement.getStudentResult(30));
    }

    @Test
    public void testMinimumPassMark() {
        StudentManagement sm = new StudentManagement();
        sm.addStudent("Test", 35);
        assertEquals(35, sm.getStudentMarks("Test"));
        assertEquals("Pass", StudentManagement.getStudentResult(35));
    }
}