import oop.evaluation.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GradeManagerTest {

    private GradeManager gradeManager;
    private Student student;
    private Exam exam1;
    private Exam exam2;
    private Exam exam3;
    private Course coursePROG1;
    private Course coursePROG2;
    private Grade gradeWithHistory;

    @BeforeEach
    void setUp() {
        gradeManager = new GradeManager();

        Teacher teacher = new Teacher(
                1, "DUPONT", "Jean", java.time.LocalDate.of(1980, java.time.Month.MAY, 15),
                "jean.dupont@school.com", "0123456789", Speciality.back_tend
        );

        Tutor tutor = new Tutor(
                1, "MARTIN", "Pierre", java.time.LocalDate.of(1975, java.time.Month.JANUARY, 10),
                "pierre.martin@email.com", "0987654321", "Père"
        );

        student = new Student(
                1, "MARTIN", "Alice", java.time.LocalDate.of(2000, java.time.Month.MARCH, 20),
                "alice.martin@student.com", "0654321987", "K1", tutor
        );

        coursePROG1 = new Course(1, Label.PROG1, 4, teacher);
        coursePROG2 = new Course(2, Label.PROG2, 6, teacher);

        exam1 = new Exam(1, "Examen Final PROG1", coursePROG1, Instant.parse("2024-01-15T09:00:00Z"), 2);
        exam2 = new Exam(2, "Partiel PROG2", coursePROG2, Instant.parse("2024-02-20T14:00:00Z"), 3);
        exam3 = new Exam(3, "Examen Final PROG2", coursePROG2, Instant.parse("2024-06-10T09:00:00Z"), 3);

        Instant initialTime = Instant.parse("2024-01-16T10:00:00Z");
        Instant reevalTime = Instant.parse("2024-01-20T14:00:00Z");
        Instant correctionTime = Instant.parse("2024-01-25T16:00:00Z");

        gradeWithHistory = new Grade(student, exam1, 12.0, "Note initiale", initialTime);
        gradeWithHistory.updateGrade(14.0, reevalTime, "Réévaluation");
        gradeWithHistory.updateGrade(15.5, correctionTime, "Correction d'erreur");

        gradeManager.addGrade(gradeWithHistory);
    }

    @Test
    void testGetExamGradeBeforeAnyChange() {
        double result = gradeManager.getExamGrade(exam1, student, Instant.parse("2024-01-15T00:00:00Z"));
        assertEquals(0.0, result);
    }

    @Test
    void testGetExamGradeAfterExam() {
        double result = gradeManager.getExamGrade(exam1, student, Instant.parse("2024-01-16T12:00:00Z"));
        assertEquals(12.0, result);
    }

    @Test
    void testGetExamGradeAfterReevaluation() {
        double result = gradeManager.getExamGrade(exam1, student, Instant.parse("2024-01-21T00:00:00Z"));
        assertEquals(14.0, result);
    }

    @Test
    void testGetExamGradeAfterCorrection() {
        double result = gradeManager.getExamGrade(exam1, student, Instant.parse("2024-01-26T00:00:00Z"));
        assertEquals(15.5, result);
    }

    @Test
    void testGetExamGradeCurrentValue() {
        double result = gradeManager.getExamGrade(exam1, student, Instant.now());
        assertEquals(15.5, result);
    }

    @Test
    void testGetCourseGradeSingleExam() {
        double result = gradeManager.getCourseGrade(coursePROG1, student, Instant.parse("2024-01-26T00:00:00Z"));
        assertEquals(15.5, result);
    }

    @Test
    void testGetCourseGradeMultipleExams() {
        Grade grade2 = new Grade(student, exam2, 10.0, "Note partiel", Instant.parse("2024-02-21T10:00:00Z"));
        Grade grade3 = new Grade(student, exam3, 16.0, "Note final", Instant.parse("2024-06-11T10:00:00Z"));

        gradeManager.addGrade(grade2);
        gradeManager.addGrade(grade3);

        double result = gradeManager.getCourseGrade(coursePROG2, student, Instant.parse("2024-06-12T00:00:00Z"));

        double expected = (10.0 * 3 + 16.0 * 3) / 6;
        assertEquals(expected, result);
    }

    @Test
    void testGetCourseGradeNoExams() {
        double result = gradeManager.getCourseGrade(coursePROG2, student, Instant.now());
        assertEquals(0.0, result);
    }

    @Test
    void testGetCourseGradeWithCoefficientCalculation() {
        Grade grade2 = new Grade(student, exam2, 8.0, "Note partiel", Instant.parse("2024-02-21T10:00:00Z"));
        Grade grade3 = new Grade(student, exam3, 12.0, "Note final", Instant.parse("2024-06-11T10:00:00Z"));

        gradeManager.addGrade(grade2);
        gradeManager.addGrade(grade3);

        double result = gradeManager.getCourseGrade(coursePROG2, student, Instant.parse("2024-06-12T00:00:00Z"));

        double expected = (8.0 * 3 + 12.0 * 3) / 6;
        assertEquals(expected, result);
    }

    @Test
    void testGetExamGradeNonExistent() {
        Student otherStudent = new Student(
                2, "OTHER", "Student", java.time.LocalDate.of(2001, java.time.Month.APRIL, 15),
                "other@student.com", "0654321988", "K2", createTutor()
        );

        double result = gradeManager.getExamGrade(exam1, otherStudent, Instant.now());
        assertEquals(0.0, result);
    }

    private Tutor createTutor() {
        return new Tutor(
                2, "OTHER", "Tutor", java.time.LocalDate.of(1976, java.time.Month.FEBRUARY, 20),
                "other.tutor@email.com", "0987654322", "Mère"
        );
    }
}
