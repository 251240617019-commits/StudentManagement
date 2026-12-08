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
        System.out.println("Student Management System - DevOps Lab");
        System.out.println("Marks 80 : " + getStudentResult(80));
        System.out.println("Marks 30 : " + getStudentResult(30));
    }
}