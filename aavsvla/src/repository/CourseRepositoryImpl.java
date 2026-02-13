package repository;

import domain.Course;
import exception.CourseNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CourseRepositoryImpl implements CourseRepository {
    private Map<Integer, Course> courses;

    public CourseRepositoryImpl() {
        this.courses = new HashMap<>();
    }

    public void add(Course course) {
        courses.put(course.getCourseId(), course);
    }

    public Course findById(int id) {
        Course course = courses.get(id);
        if (course == null) {
            throw new CourseNotFoundException("Course with ID " + id + " not found");
        }
        return course;
    }

    public List<Course> findAll() {
        return new ArrayList<>(courses.values());
    }

    public void update(Course course) {
        if (!courses.containsKey(course.getCourseId())) {
            throw new CourseNotFoundException("Course with ID " + course.getCourseId() + " not found");
        }
        courses.put(course.getCourseId(), course);
    }

    public void delete(int id) {
        if (!courses.containsKey(id)) {
            throw new CourseNotFoundException("Course with ID " + id + " not found");
        }
        courses.remove(id);
    }

    public List<Course> findByTeacherId(int teacherId) {
        List<Course> result = new ArrayList<>();
        for (Course c : courses.values()) {
            if (c.getTeacher() != null && c.getTeacher().getId() == teacherId) {
                result.add(c);
            }
        }
        return result;
    }

    public List<Course> findAvailableCourses() {
        List<Course> result = new ArrayList<>();
        for (Course c : courses.values()) {
            if (!c.isFull()) {
                result.add(c);
            }
        }
        return result;
    }
}