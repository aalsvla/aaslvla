package domain;

public class Enrollment {
    public enum Status {
        PENDING,
        CONFIRMED,
        REJECTED,
        DROPPED
    }

    private int enrollmentId;
    private Student student;
    private Course course;
    private Status status;
    private String grade;

    public Enrollment(int enrollmentId, Student student, Course course, Status status) {
        this.enrollmentId = enrollmentId;
        this.student = student;
        this.course = course;
        this.status = status;
        this.grade = null;
    }

    public int getEnrollmentId() {
        return enrollmentId;
    }

    public void setEnrollmentId(int enrollmentId) {
        this.enrollmentId = enrollmentId;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    @Override
    public String toString() {
        return "Enrollment{" +
                "enrollmentId=" + enrollmentId +
                ", student=" + student.getName() +
                ", course=" + course.getCourseName() +
                ", status=" + status +
                ", grade='" + (grade != null ? grade : "N/A") + '\'' +
                '}';
    }
}