package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class Chromosome {

    private List<Event> events = new ArrayList<>();
    private double fitness;

    public Chromosome(List<Event> events) {
        this.events = events;
    }

    public List<Event> getEvents() { return events; }

    public double getFitness() { return fitness; }
    public void setFitness(double fitness) { this.fitness = fitness; }

    public Chromosome cloneChromosome() {
        List<Event> cloned = new ArrayList<>();
        for (Event e : events) {
            cloned.add(new Event(
                    e.getCourse(),
                    e.getProfessor(),
                    e.getRoom(),
                    e.getSlot()
            ));
        }
        return new Chromosome(cloned);
    }
}
