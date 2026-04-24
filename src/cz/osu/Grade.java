package cz.osu;

import java.time.LocalDateTime;

public class Grade {
    private final Student student;
    private final Course course;
    private final int value;
    private final LocalDateTime createdAt;
    private final Lecturer lecturer;

    public Grade(Student student, Course course, int value, Lecturer lecturer) {
        this.student = student;
        this.course = course;
        this.value = value;
        this.lecturer = lecturer;
        this.createdAt = LocalDateTime.now();
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public int getValue() {
        return value;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public Lecturer getLecturer() {
        return lecturer;
    }

    @Override
    public String toString() {
        return "Grade{" +
                "student=" + student +
                ", course=" + course +
                ", value=" + value +
                ", createdAt=" + createdAt +
                ", lecturer=" + lecturer +
                '}';
    }
}