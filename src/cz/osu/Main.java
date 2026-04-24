package cz.osu;

public class Main {
    public static void main(String[] args) {
        SchoolSystem system = new SchoolSystem();

        Student student = new Student("R23160");
        Course course = new Course("7OPR2", "Object Oriented Programming 2");
        Lecturer lecturer = new Lecturer("Vajgl");

        Grade grade = system.addGrade(student, course, 2, lecturer);

        System.out.println(system);
    }
}
