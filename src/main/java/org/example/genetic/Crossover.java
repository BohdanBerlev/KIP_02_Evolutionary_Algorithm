package org.example.genetic;

import org.example.model.*;

import java.util.*;

public class Crossover {

    private Random rand = new Random();

    public Chromosome[] crossover(Chromosome p1, Chromosome p2) {
        int size = p1.getEvents().size();
        int cut = rand.nextInt(size);

        List<Event> child1 = new ArrayList<>();
        List<Event> child2 = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            if (i < cut) {
                child1.add(p1.getEvents().get(i));
                child2.add(p2.getEvents().get(i));
            } else {
                child1.add(p2.getEvents().get(i));
                child2.add(p1.getEvents().get(i));
            }
        }

        return new Chromosome[]{
                new Chromosome(child1),
                new Chromosome(child2)
        };
    }
}
