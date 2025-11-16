package oop.evaluation;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDate;

@Getter
@EqualsAndHashCode(callSuper=true)
@ToString(callSuper=true)

public class Tutor extends Person {
    private final String relationshipDescription;

    public Tutor(int id, String firstName, String lastName, LocalDate birthDate, String email, String phoneNumber, String relationshipDescription) {
        super(id, firstName, lastName, birthDate, email, phoneNumber);
        this.relationshipDescription = relationshipDescription;
    }
}
