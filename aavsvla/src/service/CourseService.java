package service;

import domain.Course;
import domain.Teacher;
import exception.CourseNotFoundException;
import repository.CourseRepository;
import java.util.List;

public class CourseService {
    private CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Course createCourse(int courseId, String courseName, String description,
                               Teacher teacher, String schedule, int maxStudents) {
        Course course = new Course(courseId, courseName, description, teacher, schedule, maxStudents);
        courseRepository.add(course);
        teacher.addCourse(course);
        System.out.println("✅ Course created successfully: " + courseName);
        return course;
    }

    public Course findCourseById(int id) {
        return courseRepository.findById(id);
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public List<Course> getAvailableCourses() {
        return courseRepository.findAvailableCourses();
    }

    public List<Course> getCoursesByTeacher(int teacherId) {
        return courseRepository.findByTeacherId(teacherId);
    }

    public void updateCourse(Course course) {
        courseRepository.update(course);
        System.out.println("✅ Course updated: " + course.getCourseName());
    }

    public void deleteCourse(int id) {
        try {
            Course course = courseRepository.findById(id);
            courseRepository.delete(id);
            System.out.println("✅ Course deleted: " + course.getCourseName());
        } catch (CourseNotFoundException e) {
            System.out.println("❌ " + e.getMessage());
        }
    }

    public void displayAllCourses() {
        List<Course> courses = courseRepository.findAll();

        if (courses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }

        System.out.println("\n=== Available Courses ===");
        for (Course course : courses) {
            System.out.println(course.getCourseName() + " - " + course.getTeacher().getName() +
                    " (" + course.getSchedule() + ") - " +
                    course.getEnrolledStudents().size() + "/" + course.getMaxStudents());
        }
    }
}