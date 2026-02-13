package service;

import domain.Enrollment;
import domain.Student;
import exception.StudentNotFoundException;
import repository.StudentRepository;
import java.util.List;

public class StudentService {
    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student registerStudent(int id, String name, String email, String studentId, String faculty) {
        Student student = new Student(id, name, email, studentId, faculty);
        studentRepository.add(student);
        System.out.println("✅ Student registered successfully: " + student.getName());
        return student;
    }

    public Student findStudentById(int id) {
        return studentRepository.findById(id);
    }

    public Student findStudentByStudentId(String studentId) {
        return studentRepository.findByStudentId(studentId);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public void updateStudent(Student student) {
        studentRepository.update(student);
        System.out.println("✅ Student updated: " + student.getName());
    }

    public void deleteStudent(int id) {
        studentRepository.delete(id);
        System.out.println("✅ Student deleted with ID: " + id);
    }

    public void displayStudentEnrollments(int studentId) {
        try {
            Student student = studentRepository.findById(studentId);
            System.out.println("\n=== Enrollments for " + student.getName() + " ===");

            if (student.getEnrollments().isEmpty()) {
                System.out.println("No enrollments found.");
                return;
            }

            for (Enrollment enrollment : student.getEnrollments()) {
                System.out.println("- " + enrollment.getCourse().getCourseName() +
                        " [" + enrollment.getStatus() + "] " +
                        "Grade: " + (enrollment.getGrade() != null ? enrollment.getGrade() : "N/A"));
            }
        } catch (StudentNotFoundException e) {
            System.out.println("❌ " + e.getMessage());
        }
    }
}