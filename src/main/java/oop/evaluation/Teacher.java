package oop.evaluation;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDate;

@Getter
@EqualsAndHashCode(callSuper=true)
@ToString(callSuper = true)

public class Teacher extends Person {
    private final Speciality speciality;

    public Teacher(int id, String firstName, String lastName, LocalDate birthDate, String email, String phoneNumber, Speciality speciality) {
        super(id, firstName, lastName, birthDate, email, phoneNumber);
        this.speciality = speciality;
    }
}
