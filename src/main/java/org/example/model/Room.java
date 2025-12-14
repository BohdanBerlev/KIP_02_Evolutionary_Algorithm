package org.example.model;

public class Room {

    private int id;
    private String type;

    public Room(int id, String type) {
        this.id = id;
        this.type = type;
    }

    public int getId() { return id; }
    public String getType() { return type; }
}

