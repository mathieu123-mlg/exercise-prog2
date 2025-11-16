package oop.evaluation;

import java.time.Instant;
import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static Teacher createTeacher() {
        return new Teacher(
                1, "DUPONT", "Jean", LocalDate.of(1980, Month.MAY, 15),
                "jean.dupont@school.com", "0123456789", Speciality.back_tend
        );
    }

    public static Tutor createTutor() {
        return new Tutor(
                1, "MARTIN", "Pierre", LocalDate.of(1975, Month.JANUARY, 10),
                "pierre.martin@email.com", "0987654321", "Père"
        );
    }

    public static Student createStudent() {
        return new Student(
                1, "MARTIN", "Alice", LocalDate.of(2000, Month.MARCH, 20),
                "alice.martin@student.com", "0654321987", "K1", createTutor()
        );
    }

    public static Course createCoursePROG1() {
        return new Course(1, Label.PROG1, 4, createTeacher());
    }

    public static Course createCoursePROG2() {
        return new Course(2, Label.PROG2, 6, createTeacher());
    }

    public static Exam createExam1() {
        return new Exam(
                1, "Examen Final PROG1", createCoursePROG1(),
                Instant.parse("2024-01-15T09:00:00Z"), 2
        );
    }

    public static Exam createExam2() {
        return new Exam(
                2, "Partiel PROG2", createCoursePROG2(),
                Instant.parse("2024-02-20T14:00:00Z"), 3
        );
    }

    public static Exam createExam3() {
        return new Exam(
                3, "Examen Final PROG2", createCoursePROG2(),
                Instant.parse("2024-06-10T09:00:00Z"), 3
        );
    }

    public static Grade createGradeWithHistory() {
        Student student = createStudent();
        Exam exam = createExam1();

        Instant initialTime = Instant.parse("2024-01-16T10:00:00Z");
        Instant reevalTime = Instant.parse("2024-01-20T14:00:00Z");
        Instant correctionTime = Instant.parse("2024-01-25T16:00:00Z");

        Grade grade = new Grade(student, exam, 12.0, "Note initiale", initialTime);

        grade.updateGrade(14.0, reevalTime, "Réévaluation");
        grade.updateGrade(15.5, correctionTime, "Correction d'erreur");
        grade.updateGrade(15.5, "Aucun");

        return grade;
    }

    public static Promotion createPromotion() {
        Promotion promotion = new Promotion("Promotion 2024");
        promotion.addGroup("K1");
        promotion.addGroup("K2");
        promotion.addGroup("K3");
        return promotion;
    }

//    public static void main(String[] args) {
//        var tutor = new Tutor(1, "RAKOTO", "Tutor", LocalDate.of(2025, 5, 2), "tutor@gmail.com", "038931334", "Aucun");
//        var student = new Student(
//                1, "RAKOTO", "M", LocalDate.of(1990, Month.AUGUST, 23), null, null, "K1",
//                tutor
//        );
//        var teacher = new Teacher(
//                1, "RAKOTO", "M", LocalDate.of(1990, Month.AUGUST, 23), null, null, Speciality.front_tend
//        );
////        System.out.println(student.toString());
////        System.out.println(teacher.toString());
////        System.out.println(tutor.toString());
//        List<Grade> grade = new ArrayList<>();
//        grade.add(createGradeWithHistory());
//        var m = new GradeManager(grade);
////        System.out.println(m);
//        System.out.println(createGradeWithHistory().getHistory_of_grade());
//        System.out.println(createGradeWithHistory().getValues());
//        System.out.println(createGradeWithHistory().getGradeAtTime(Instant.parse("2024-01-15T09:00:00Z")));
////        System.out.println(m.getExamGrade(createExam1(), createStudent(), Instant.parse("2024-01-15T09:00:00Z")));
//    }
public static void main(String[] args) {
    Grade grade = createGradeWithHistory();

    System.out.println("\n");
    System.out.println("Avant tout changement: " +
            grade.getGradeAtTime(Instant.parse("2024-01-15T00:00:00Z")));

    System.out.println("Juste après l'examen: " +
            grade.getGradeAtTime(Instant.parse("2024-01-16T12:00:00Z")));

    System.out.println("Après réévaluation: " +
            grade.getGradeAtTime(Instant.parse("2024-01-21T00:00:00Z")));

    System.out.println("Après correction: " +
            grade.getGradeAtTime(Instant.parse("2024-01-26T00:00:00Z")));

    System.out.println("Note actuelle: " + grade.getValues());
}
}