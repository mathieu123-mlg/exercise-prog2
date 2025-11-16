package oop.evaluation;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDate;

@Getter
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)

public class Student extends Person {
    private final String group;
    private final Tutor tutor;

    public Student(int id, String firstName, String lastName, LocalDate birthDate, String email, String phoneNumber, String group) {
        super(id, firstName, lastName, birthDate, email, phoneNumber);
        this.group = group;
        this.tutor = null;
    }

    public Student(int id, String firstName, String lastName, LocalDate birthDate, String email, String phoneNumber, String group, Tutor tutor) {
        super(id, firstName, lastName, birthDate, email, phoneNumber);
        this.group = group;
        this.tutor = tutor;
    }
}
