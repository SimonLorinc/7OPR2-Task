package cz.osu;

import java.util.*;

public class SchoolSystem {

    private Set<Student> students = new HashSet<>();
    private Set<Course> courses = new HashSet<>();

    private Map<Student, Map<Course, Grade>> grades = new HashMap<>();

    public Set<Student> getStudents() {
        return students;
    }

    public void setStudents(Set<Student> students) {
        this.students = students;
    }

    public Set<Course> getCourses() {
        return courses;
    }

    public void setCourses(Set<Course> courses) {
        this.courses = courses;
    }

    public Grade addGrade(Student student, Course course, int value, Lecturer lecturer) {
        grades.putIfAbsent(student, new HashMap<>());

        if (grades.get(student).containsKey(course)) {
            throw new IllegalArgumentException("Student already has grade in this course");
        }

        Grade grade = new Grade(student, course, value, lecturer);
        grades.get(student).put(course, grade);

        return grade;
    }

    public Grade getGrade(Student student, Course course) {
        if (!grades.containsKey(student)) {
            return null;
        }
        return grades.get(student).get(course);
    }

    @Override
    public String toString() {
        return "SchoolSystem{" +
                "students=" + students +
                ", courses=" + courses +
                ", grades=" + grades +
                '}';
    }
}
