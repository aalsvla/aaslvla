package observer;

import domain.Student;

public class StudentObserver implements Observer {
    private Student student;

    public StudentObserver(Student student) {
        this.student = student;
    }

    public void update(String message) {
        System.out.println("\n📧 NOTIFICATION for " + student.getName() + ":");
        System.out.println("   " + message);
    }

    public Student getStudent() {
        return student;
    }
}