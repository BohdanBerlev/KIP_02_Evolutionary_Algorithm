package org.example.model;

public class Event {

    private Course course;
    private Professor professor;
    private Room room;
    private int slot;

    public Event(Course course, Professor professor, Room room, int slot) {
        this.course = course;
        this.professor = professor;
        this.room = room;
        this.slot = slot;
    }

    public Course getCourse() { return course; }
    public Professor getProfessor() { return professor; }
    public Room getRoom() { return room; }
    public int getSlot() { return slot; }

    public void setProfessor(Professor professor) { this.professor = professor; }
    public void setRoom(Room room) { this.room = room; }
    public void setSlot(int slot) { this.slot = slot; }
}
