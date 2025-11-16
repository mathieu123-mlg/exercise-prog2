package oop.evaluation;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import java.time.Instant;

@Getter
@ToString
@AllArgsConstructor
@EqualsAndHashCode

public class Exam {
    private int id;
    private String label;
    private Course course;
    private Instant examDate;
    private int coefficient;
}
