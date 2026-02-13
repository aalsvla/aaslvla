package factory;

import domain.Person;
import domain.Student;
import domain.Teacher;

public class UserFactory {
    private static int studentIdCounter = 1000;
    private static int teacherIdCounter = 2000;

    public static Student createStudent(int id, String name, String email, String faculty) {
        String studentId = "S" + (studentIdCounter++);
        return new Student(id, name, email, studentId, faculty);
    }

    public static Teacher createTeacher(int id, String name, String email, String department, String position) {
        return new Teacher(id, name, email, department, position);
    }

    public static Person createUser(String type, int id, String name, String email,
                                    String facultyOrDept, String position) {
        if (type.equalsIgnoreCase("student")) {
            return createStudent(id, name, email, facultyOrDept);
        } else if (type.equalsIgnoreCase("teacher")) {
            return createTeacher(id, name, email, facultyOrDept, position);
        }
        throw new IllegalArgumentException("Unknown user type: " + type);
    }
}