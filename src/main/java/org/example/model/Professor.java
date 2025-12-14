package org.example.model;

import java.util.List;

public class Professor {

    private String name;
    private List<Integer> preferredSlots;
    private List<Integer> forbiddenSlots;

    public Professor(String name, List<Integer> preferredSlots, List<Integer> forbiddenSlots) {
        this.name = name;
        this.preferredSlots = preferredSlots;
        this.forbiddenSlots = forbiddenSlots;
    }

    public String getName() { return name; }
    public List<Integer> getPreferredSlots() { return preferredSlots; }
    public List<Integer> getForbiddenSlots() { return forbiddenSlots; }
}
