package service;

import observer.EnrollmentNotifier;
import observer.Observer;
import observer.StudentObserver;
import domain.Student;
import java.util.HashMap;
import java.util.Map;

public class NotificationService {
    private EnrollmentNotifier notifier;
    private Map<Integer, StudentObserver> studentObservers;

    public NotificationService() {
        this.notifier = new EnrollmentNotifier();
        this.studentObservers = new HashMap<>();
    }

    public void subscribeStudent(Student student) {
        StudentObserver observer = new StudentObserver(student);
        studentObservers.put(student.getId(), observer);
        notifier.attach(observer);
        System.out.println("📬 " + student.getName() + " subscribed to notifications");
    }

    public void unsubscribeStudent(int studentId) {
        StudentObserver observer = studentObservers.get(studentId);
        if (observer != null) {
            notifier.detach(observer);
            studentObservers.remove(studentId);
            System.out.println("📭 Student unsubscribed from notifications");
        }
    }

    public void notifyAll(String message) {
        System.out.println("\n📢 Broadcasting notification to all subscribers...");
        notifier.notifyObservers(message);
    }

    public void notifyStudent(int studentId, String message) {
        StudentObserver observer = studentObservers.get(studentId);
        if (observer != null) {
            notifier.notifySpecificObserver(observer, message);
        }
    }

    public EnrollmentNotifier getNotifier() {
        return notifier;
    }
}