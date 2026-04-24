package tests;

import cz.osu.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GradeFunctionalityTest {

    @Test
    void shouldCreateGradeForStudentInCourse() {
        SchoolSystem system = new SchoolSystem();

        Student student = new Student("R23160");
        Course course = new Course("7OPR2", "Object Oriented Programming 2");
        Lecturer lecturer = new Lecturer("Vajgl");

        Grade grade = system.addGrade(student, course, 1, lecturer);

        assertNotNull(grade);
        assertEquals(1, grade.getValue());
        assertEquals(student, grade.getStudent());
        assertEquals(course, grade.getCourse());
        assertEquals(lecturer, grade.getLecturer());
        assertNotNull(grade.getCreatedAt());
    }

    @Test
    void shouldNotAllowDuplicateGradeForStudentInCourse() {
        SchoolSystem system = new SchoolSystem();

        Student student = new Student("R23160");
        Course course = new Course("7OPR2", "Object Oriented Programming 2");
        Lecturer lecturer = new Lecturer("Vajgl");

        system.addGrade(student, course, 2, lecturer);

        assertThrows(IllegalArgumentException.class,
                () -> system.addGrade(student, course, 1, lecturer));
    }
}
