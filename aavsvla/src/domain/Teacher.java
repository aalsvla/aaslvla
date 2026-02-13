package domain;

import java.util.ArrayList;
import java.util.List;

public class Teacher extends Person {
    private String department;
    private String position;
    private List<Course> courses;

    public Teacher(int id, String name, String email, String department, String position) {
        super(id, name, email);
        this.department = department;
        this.position = position;
        this.courses = new ArrayList<>();
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public void addCourse(Course course) {
        this.courses.add(course);
    }

    public void removeCourse(Course course) {
        this.courses.remove(course);
    }

    @Override
    public String toString() {
        return "Teacher{" +
                "id=" + getId() +
                ", name='" + getName() + '\'' +
                ", department='" + department + '\'' +
                ", position='" + position + '\'' +
                ", courses=" + courses.size() +
                '}';
    }
}