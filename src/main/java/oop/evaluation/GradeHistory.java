package oop.evaluation;

import lombok.*;

import java.time.Instant;

@Getter
@AllArgsConstructor
@ToString
@EqualsAndHashCode

public class GradeHistory {
    private final double value;
    private final Instant timestamp;
    private final String reason;
}
