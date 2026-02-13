package repository;

import domain.Enrollment;
import exception.EnrollmentNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EnrollmentRepositoryImpl implements EnrollmentRepository {
    private Map<Integer, Enrollment> enrollments;

    public EnrollmentRepositoryImpl() {
        this.enrollments = new HashMap<>();
    }

    public void add(Enrollment enrollment) {
        enrollments.put(enrollment.getEnrollmentId(), enrollment);
    }

    public Enrollment findById(int id) {
        Enrollment enrollment = enrollments.get(id);
        if (enrollment == null) {
            throw new EnrollmentNotFoundException("Enrollment with ID " + id + " not found");
        }
        return enrollment;
    }

    public List<Enrollment> findAll() {
        return new ArrayList<>(enrollments.values());
    }

    public void update(Enrollment enrollment) {
        if (!enrollments.containsKey(enrollment.getEnrollmentId())) {
            throw new EnrollmentNotFoundException("Enrollment with ID " + enrollment.getEnrollmentId() + " not found");
        }
        enrollments.put(enrollment.getEnrollmentId(), enrollment);
    }

    public void delete(int id) {
        if (!enrollments.containsKey(id)) {
            throw new EnrollmentNotFoundException("Enrollment with ID " + id + " not found");
        }
        enrollments.remove(id);
    }

    public List<Enrollment> findByStudentId(int studentId) {
        List<Enrollment> result = new ArrayList<>();
        for (Enrollment e : enrollments.values()) {
            if (e.getStudent().getId() == studentId) {
                result.add(e);
            }
        }
        return result;
    }

    public List<Enrollment> findByCourseId(int courseId) {
        List<Enrollment> result = new ArrayList<>();
        for (Enrollment e : enrollments.values()) {
            if (e.getCourse().getCourseId() == courseId) {
                result.add(e);
            }
        }
        return result;
    }

    public Enrollment findByStudentAndCourse(int studentId, int courseId) {
        for (Enrollment e : enrollments.values()) {
            if (e.getStudent().getId() == studentId &&
                    e.getCourse().getCourseId() == courseId) {
                return e;
            }
        }
        return null;
    }
}