package repository;

import domain.Teacher;
import exception.TeacherNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TeacherRepositoryImpl implements TeacherRepository {
    private Map<Integer, Teacher> teachers;

    public TeacherRepositoryImpl() {
        this.teachers = new HashMap<>();
    }

    public void add(Teacher teacher) {
        teachers.put(teacher.getId(), teacher);
    }

    public Teacher findById(int id) {
        Teacher teacher = teachers.get(id);
        if (teacher == null) {
            throw new TeacherNotFoundException("Teacher with ID " + id + " not found");
        }
        return teacher;
    }

    public List<Teacher> findAll() {
        return new ArrayList<>(teachers.values());
    }

    public void update(Teacher teacher) {
        if (!teachers.containsKey(teacher.getId())) {
            throw new TeacherNotFoundException("Teacher with ID " + teacher.getId() + " not found");
        }
        teachers.put(teacher.getId(), teacher);
    }

    public void delete(int id) {
        if (!teachers.containsKey(id)) {
            throw new TeacherNotFoundException("Teacher with ID " + id + " not found");
        }
        teachers.remove(id);
    }

    public List<Teacher> findByDepartment(String department) {
        List<Teacher> result = new ArrayList<>();
        for (Teacher t : teachers.values()) {
            if (t.getDepartment().equalsIgnoreCase(department)) {
                result.add(t);
            }
        }
        return result;
    }
}