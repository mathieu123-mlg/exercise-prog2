package oop.evaluation;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
@AllArgsConstructor
@EqualsAndHashCode

public class Course {
    private int id;
    private Label label;
    private int credits;
    private Teacher teacher;
}
