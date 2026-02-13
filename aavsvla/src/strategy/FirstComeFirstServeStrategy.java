package strategy;

import domain.Course;
import domain.Student;

public class FirstComeFirstServeStrategy implements EnrollmentStrategy {

    public boolean canEnroll(Student student, Course course) {
        return !course.isFull();
    }

    public String getStrategyName() {
        return "First Come First Serve";
    }
}