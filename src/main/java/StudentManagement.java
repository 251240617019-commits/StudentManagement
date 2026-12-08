import java.util.HashMap;

public class StudentManagement {
    private HashMap<String, Integer> students = new HashMap<>();

    public void addStudent(String name, int marks) {
        students.put(name, marks);
    }

    public int getStudentMarks(String name) {
        return students.get(name);
    }

    public static String getStudentResult(int marks) {
        if (marks >= 35) {
            return "Pass";
        } else {
            return "Fail";
        }
    }

   public static void main(String[] args) {
    System.out.println("STUDENT MANAGEMENT SYSTEM");
    System.out.println("-------------------------");
    System.out.println("Student Name: Arun");
    System.out.println("Register Number: 101");
    System.out.println("Marks: 75");
    System.out.println("Result: " + getStudentResult(75));
}
}