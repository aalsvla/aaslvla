package repository;

import domain.Teacher;
import java.util.List;

public interface TeacherRepository {
    void add(Teacher teacher);
    Teacher findById(int id);
    List<Teacher> findAll();
    void update(Teacher teacher);
    void delete(int id);
    List<Teacher> findByDepartment(String department);
}