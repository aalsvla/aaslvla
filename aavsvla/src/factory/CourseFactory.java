package factory;

import domain.Course;
import domain.Teacher;

public class CourseFactory {
    private static int courseIdCounter = 100;

    public static Course createCourse(String courseName, String description,
                                      Teacher teacher, String schedule, int maxStudents) {
        int courseId = courseIdCounter++;
        return new Course(courseId, courseName, description, teacher, schedule, maxStudents);
    }

    public static Course createCourse(String courseName, Teacher teacher,
                                      String schedule, int maxStudents) {
        return createCourse(courseName, "No description provided", teacher, schedule, maxStudents);
    }
}