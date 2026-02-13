package strategy;

import domain.Course;
import domain.Student;

public interface EnrollmentStrategy {
    boolean canEnroll(Student student, Course course);
    String getStrategyName();
}