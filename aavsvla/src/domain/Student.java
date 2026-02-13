package domain;

import java.util.ArrayList;
import java.util.List;

public class Student extends Person {
    private String studentId;
    private String faculty;
    private List<Enrollment> enrollments;

    public Student(int id, String name, String email, String studentId, String faculty) {
        super(id, name, email);
        this.studentId = studentId;
        this.faculty = faculty;
        this.enrollments = new ArrayList<>();
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getFaculty() {
        return faculty;
    }

    public void setFaculty(String faculty) {
        this.faculty = faculty;
    }

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }

    public void setEnrollments(List<Enrollment> enrollments) {
        this.enrollments = enrollments;
    }

    public void addEnrollment(Enrollment enrollment) {
        this.enrollments.add(enrollment);
    }

    public void removeEnrollment(Enrollment enrollment) {
        this.enrollments.remove(enrollment);
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + getId() +
                ", name='" + getName() + '\'' +
                ", studentId='" + studentId + '\'' +
                ", faculty='" + faculty + '\'' +
                ", enrollments=" + enrollments.size() +
                '}';
    }
}