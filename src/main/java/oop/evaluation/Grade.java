package oop.evaluation;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Getter
@ToString
@EqualsAndHashCode

public class Grade {
    private final Student student;
    private final Exam exam;
    private double values;
    private final List<GradeHistory> history_of_grade;

    public Grade(Student student, Exam exam) {
        this.student = student;
        this.exam = exam;
        this.values = 0;
        this.history_of_grade = new ArrayList<>();
    }

    public Grade(Student student, Exam exam, double value, String reason, Instant timestamp) {
        this.student = student;
        this.exam = exam;
        this.values = value;
        this.history_of_grade = new ArrayList<>();
        this.history_of_grade.add(new GradeHistory(value, timestamp, reason));
    }

    public Grade(Student student, Exam exam, double value, String reason) {
        this.student = student;
        this.exam = exam;
        this.values = value;
        this.history_of_grade = new ArrayList<>();
        this.history_of_grade.add(new GradeHistory(value, Instant.now(), reason));
    }

    public void updateGrade(double newValue, String reason) {
        this.values = newValue;
        this.history_of_grade.add(new GradeHistory(newValue, Instant.now(), reason));
    }

    public void updateGrade(double newValue, Instant t, String reason) {
        this.values = newValue;
        this.history_of_grade.add(new GradeHistory(newValue, t, reason));
    }

    public double getGradeAtTime(Instant timestamp) {
        if (history_of_grade.isEmpty()) {
            return 0.0;
        }

        return history_of_grade.stream()
                .filter(entry -> !entry.getTimestamp().isAfter(timestamp))
                .max(Comparator.comparing(GradeHistory::getTimestamp))
                .map(GradeHistory::getValue)
                .orElse(0.0);
    }
}
