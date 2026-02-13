package repository;

import domain.Student;
import exception.StudentNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StudentRepositoryImpl implements StudentRepository {
    private Map<Integer, Student> students;

    public StudentRepositoryImpl() {
        this.students = new HashMap<>();
    }

    public void add(Student student) {
        students.put(student.getId(), student);
    }

    public Student findById(int id) {
        Student student = students.get(id);
        if (student == null) {
            throw new StudentNotFoundException("Student with ID " + id + " not found");
        }
        return student;
    }

    public List<Student> findAll() {
        return new ArrayList<>(students.values());
    }

    public void update(Student student) {
        if (!students.containsKey(student.getId())) {
            throw new StudentNotFoundException("Student with ID " + student.getId() + " not found");
        }
        students.put(student.getId(), student);
    }

    public void delete(int id) {
        if (!students.containsKey(id)) {
            throw new StudentNotFoundException("Student with ID " + id + " not found");
        }
        students.remove(id);
    }

    public Student findByStudentId(String studentId) {
        for (Student s : students.values()) {
            if (s.getStudentId().equals(studentId)) {
                return s;
            }
        }
        throw new StudentNotFoundException("Student with student ID " + studentId + " not found");
    }
}