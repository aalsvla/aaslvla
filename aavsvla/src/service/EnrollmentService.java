package service;

import domain.Course;
import domain.Enrollment;
import domain.Enrollment.Status;
import domain.Student;
import exception.CourseFullException;
import exception.InvalidEnrollmentException;
import observer.EnrollmentNotifier;
import observer.StudentObserver;
import repository.CourseRepository;
import repository.EnrollmentRepository;
import repository.StudentRepository;
import strategy.EnrollmentStrategy;
import strategy.WaitlistStrategy;
import java.util.List;

public class EnrollmentService {
    private EnrollmentRepository enrollmentRepository;
    private StudentRepository studentRepository;
    private CourseRepository courseRepository;
    private EnrollmentStrategy enrollmentStrategy;
    private EnrollmentNotifier notifier;
    private int enrollmentIdCounter = 1;

    public EnrollmentService(EnrollmentRepository enrollmentRepository,
                             StudentRepository studentRepository,
                             CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.enrollmentStrategy = new WaitlistStrategy();
        this.notifier = new EnrollmentNotifier();
    }

    public void setEnrollmentStrategy(EnrollmentStrategy strategy) {
        this.enrollmentStrategy = strategy;
        System.out.println("📋 Enrollment strategy set to: " + strategy.getStrategyName());
    }

    public EnrollmentStrategy getEnrollmentStrategy() {
        return enrollmentStrategy;
    }

    public Enrollment enrollStudent(int studentId, int courseId) {
        try {
            Student student = studentRepository.findById(studentId);
            Course course = courseRepository.findById(courseId);

            Enrollment existing = enrollmentRepository.findByStudentAndCourse(studentId, courseId);
            if (existing != null && existing.getStatus() != Status.DROPPED) {
                throw new InvalidEnrollmentException("Student is already enrolled in this course");
            }

            if (!enrollmentStrategy.canEnroll(student, course)) {
                throw new CourseFullException("Course is full and student cannot be enrolled");
            }

            Enrollment enrollment;
            StudentObserver observer = new StudentObserver(student);

            if (course.isFull()) {
                enrollment = new Enrollment(enrollmentIdCounter++, student, course, Status.PENDING);
                course.addToWaitlist(student);
                notifier.attach(observer);
                System.out.println("⏳ Student added to waitlist: " + student.getName() +
                        " for " + course.getCourseName());
            } else {
                enrollment = new Enrollment(enrollmentIdCounter++, student, course, Status.CONFIRMED);
                course.addStudent(student);
                System.out.println("✅ Student enrolled: " + student.getName() +
                        " in " + course.getCourseName());

                observer.update("You have been successfully enrolled in " + course.getCourseName());
            }

            enrollmentRepository.add(enrollment);
            student.addEnrollment(enrollment);

            studentRepository.update(student);
            courseRepository.update(course);

            return enrollment;
        } catch (Exception e) {
            System.out.println("❌ Enrollment failed: " + e.getMessage());
            throw e;
        }
    }

    public void dropCourse(int studentId, int courseId) {
        try {
            Student student = studentRepository.findById(studentId);
            Course course = courseRepository.findById(courseId);

            Enrollment enrollment = enrollmentRepository.findByStudentAndCourse(studentId, courseId);
            if (enrollment == null) {
                throw new InvalidEnrollmentException("Enrollment not found");
            }

            enrollment.setStatus(Status.DROPPED);
            course.removeStudent(student);
            student.removeEnrollment(enrollment);

            enrollmentRepository.update(enrollment);
            courseRepository.update(course);
            studentRepository.update(student);

            System.out.println("✅ Course dropped: " + student.getName() +
                    " dropped " + course.getCourseName());

            promoteFromWaitlist(course);

        } catch (Exception e) {
            System.out.println("❌ Drop failed: " + e.getMessage());
        }
    }

    private void promoteFromWaitlist(Course course) {
        if (!course.getWaitlist().isEmpty() && !course.isFull()) {
            Student nextStudent = course.getWaitlist().get(0);
            course.removeFromWaitlist(nextStudent);
            course.addStudent(nextStudent);

            Enrollment enrollment = enrollmentRepository.findByStudentAndCourse(
                    nextStudent.getId(), course.getCourseId());

            if (enrollment != null) {
                enrollment.setStatus(Status.CONFIRMED);
                enrollmentRepository.update(enrollment);
            }

            courseRepository.update(course);

            StudentObserver observer = new StudentObserver(nextStudent);
            observer.update("A spot opened up! You are now enrolled in " + course.getCourseName());

            System.out.println("🎉 Promoted from waitlist: " + nextStudent.getName() +
                    " enrolled in " + course.getCourseName());
        }
    }

    public void assignGrade(int enrollmentId, String grade) {
        try {
            Enrollment enrollment = enrollmentRepository.findById(enrollmentId);
            enrollment.setGrade(grade);
            enrollmentRepository.update(enrollment);
            System.out.println("✅ Grade assigned: " + grade + " for " +
                    enrollment.getStudent().getName() + " in " +
                    enrollment.getCourse().getCourseName());
        } catch (Exception e) {
            System.out.println("❌ Grade assignment failed: " + e.getMessage());
        }
    }

    public void updateEnrollmentStatus(int enrollmentId, Status status) {
        try {
            Enrollment enrollment = enrollmentRepository.findById(enrollmentId);
            enrollment.setStatus(status);
            enrollmentRepository.update(enrollment);
            System.out.println("✅ Enrollment status updated to: " + status);
        } catch (Exception e) {
            System.out.println("❌ Status update failed: " + e.getMessage());
        }
    }

    public List<Enrollment> getStudentEnrollments(int studentId) {
        return enrollmentRepository.findByStudentId(studentId);
    }

    public List<Enrollment> getCourseEnrollments(int courseId) {
        return enrollmentRepository.findByCourseId(courseId);
    }

    public void displayEnrollmentReport() {
        List<Enrollment> enrollments = enrollmentRepository.findAll();

        System.out.println("\n=== Enrollment Report ===");
        System.out.println("Total Enrollments: " + enrollments.size());

        long confirmed = enrollments.stream().filter(e -> e.getStatus() == Status.CONFIRMED).count();
        long pending = enrollments.stream().filter(e -> e.getStatus() == Status.PENDING).count();
        long dropped = enrollments.stream().filter(e -> e.getStatus() == Status.DROPPED).count();

        System.out.println("Confirmed: " + confirmed);
        System.out.println("Pending (Waitlist): " + pending);
        System.out.println("Dropped: " + dropped);
    }
}