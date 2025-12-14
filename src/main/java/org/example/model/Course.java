package org.example.model;

import java.util.List;

public class Course {

    private String name;
    private String requiredRoomType;
    private List<Professor> allowedProfessors;
    private int eventsPerWeek;

    public Course(String name, String requiredRoomType,
                  List<Professor> allowedProfessors, int eventsPerWeek) {
        this.name = name;
        this.requiredRoomType = requiredRoomType;
        this.allowedProfessors = allowedProfessors;
        this.eventsPerWeek = eventsPerWeek;
    }

    public String getName() { return name; }
    public String getRequiredRoomType() { return requiredRoomType; }
    public List<Professor> getAllowedProfessors() { return allowedProfessors; }
    public int getEventsPerWeek() { return eventsPerWeek; }
}
