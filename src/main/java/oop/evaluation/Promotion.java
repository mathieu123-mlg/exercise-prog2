package oop.evaluation;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.HashSet;
import java.util.Set;

@Getter
@AllArgsConstructor

public class Promotion {
    private String name;
    private Set<String> group;

    public Promotion(String name) {
        this.name = name;
        this.group = new HashSet<>();
    }

    public void addGroup(String group) {
        this.group.add(group);
    }
}
