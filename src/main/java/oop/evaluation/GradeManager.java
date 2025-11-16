package oop.evaluation;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Getter
@AllArgsConstructor
@ToString
@EqualsAndHashCode

public class GradeManager {
    private List<Grade> grades;

    public GradeManager() {
        this.grades = new ArrayList<>();
    }

    public double getExamGrade(Exam exam, Student student, Instant t) {
        return grades.stream()
                .filter(grade -> grade.getStudent().equals(student))
                .filter(grade -> grade.getExam().equals(exam))
                .findFirst()
                .map(grade -> grade.getGradeAtTime(t))
                .orElse(0.0);
    }

    public double getCourseGrade(Course course, Student student, Instant t) {
        List<Grade> courseGrades = grades.stream()
                .filter(grade -> grade.getStudent().equals(student))
                .filter(grade -> grade.getExam().getCourse().equals(course))
                .toList();

        if (courseGrades.isEmpty()) {
            return 0.0;
        }

        double totalWeightedGrade = 0.0;
        int totalCoefficient = 0;

        for (Grade grade : courseGrades) {
            double gradeValue = grade.getGradeAtTime(t);
            int coefficient = grade.getExam().getCoefficient();
            totalWeightedGrade += gradeValue * coefficient;
            totalCoefficient += coefficient;
        }

        return totalCoefficient > 0 ? totalWeightedGrade / totalCoefficient : 0.0;
    }

    public void addGrade(Grade grade) {
        this.grades.add(grade);
    }
}
