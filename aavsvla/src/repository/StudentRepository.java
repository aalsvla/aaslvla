package repository;

import domain.Student;
import java.util.List;

public interface StudentRepository {
    void add(Student student);
    Student findById(int id);
    List<Student> findAll();
    void update(Student student);
    void delete(int id);
    Student findByStudentId(String studentId);
}