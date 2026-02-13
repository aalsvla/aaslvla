package repository;

import domain.Enrollment;
import java.util.List;

public interface EnrollmentRepository {
    void add(Enrollment enrollment);
    Enrollment findById(int id);
    List<Enrollment> findAll();
    void update(Enrollment enrollment);
    void delete(int id);
    List<Enrollment> findByStudentId(int studentId);
    List<Enrollment> findByCourseId(int courseId);
    Enrollment findByStudentAndCourse(int studentId, int courseId);
}