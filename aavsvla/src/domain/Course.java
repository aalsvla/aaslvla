package domain;

import java.util.ArrayList;
import java.util.List;

public class Course {
    private int courseId;
    private String courseName;
    private String description;
    private Teacher teacher;
    private String schedule;
    private int maxStudents;
    private List<Student> enrolledStudents;
    private List<Student> waitlist;

    public Course(int courseId, String courseName, String description, Teacher teacher,
                  String schedule, int maxStudents) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.description = description;
        this.teacher = teacher;
        this.schedule = schedule;
        this.maxStudents = maxStudents;
        this.enrolledStudents = new ArrayList<>();
        this.waitlist = new ArrayList<>();
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }

    public String getSchedule() {
        return schedule;
    }

    public void setSchedule(String schedule) {
        this.schedule = schedule;
    }

    public int getMaxStudents() {
        return maxStudents;
    }

    public void setMaxStudents(int maxStudents) {
        this.maxStudents = maxStudents;
    }

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    public void setEnrolledStudents(List<Student> enrolledStudents) {
        this.enrolledStudents = enrolledStudents;
    }

    public List<Student> getWaitlist() {
        return waitlist;
    }

    public void setWaitlist(List<Student> waitlist) {
        this.waitlist = waitlist;
    }

    public boolean isFull() {
        return enrolledStudents.size() >= maxStudents;
    }

    public int getAvailableSpots() {
        return maxStudents - enrolledStudents.size();
    }

    public void addStudent(Student student) {
        if (!isFull()) {
            enrolledStudents.add(student);
        }
    }

    public void removeStudent(Student student) {
        enrolledStudents.remove(student);
    }

    public void addToWaitlist(Student student) {
        if (!waitlist.contains(student)) {
            waitlist.add(student);
        }
    }

    public void removeFromWaitlist(Student student) {
        waitlist.remove(student);
    }

    @Override
    public String toString() {
        return "Course{" +
                "courseId=" + courseId +
                ", courseName='" + courseName + '\'' +
                ", teacher=" + (teacher != null ? teacher.getName() : "N/A") +
                ", schedule='" + schedule + '\'' +
                ", enrolled=" + enrolledStudents.size() + "/" + maxStudents +
                ", waitlist=" + waitlist.size() +
                '}';
    }
}