package strategy;

import domain.Course;
import domain.Student;

public class PriorityEnrollmentStrategy implements EnrollmentStrategy {

    public boolean canEnroll(Student student, Course course) {
        if (!course.isFull()) {
            return true;
        }

        String faculty = student.getFaculty();
        if (faculty.equalsIgnoreCase("Computer Science") ||
                faculty.equalsIgnoreCase("Engineering")) {
            return course.getAvailableSpots() > 0;
        }

        return false;
    }

    public String getStrategyName() {
        return "Priority Enrollment (CS/Engineering)";
    }
}