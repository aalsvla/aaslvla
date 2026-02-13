package strategy;

import domain.Course;
import domain.Student;

public class WaitlistStrategy implements EnrollmentStrategy {

    public boolean canEnroll(Student student, Course course) {
        return true;
    }

    public String getStrategyName() {
        return "Waitlist Strategy";
    }
}