package org.example.genetic;

import org.example.model.*;

import java.util.List;
import java.util.Random;

public class Mutation {

    private Random rand = new Random();

    public void mutate(Chromosome chromosome,
                       List<Professor> professors,
                       List<Room> rooms,
                       int totalSlots) {

        for (Event e : chromosome.getEvents()) {
            if (rand.nextDouble() < 0.05) {  // 5%
                e.setSlot(rand.nextInt(totalSlots));
                e.setRoom(rooms.get(rand.nextInt(rooms.size())));
                e.setProfessor(professors.get(rand.nextInt(professors.size())));
            }
        }
    }
}
