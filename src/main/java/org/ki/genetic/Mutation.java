package org.ki.genetic;

import java.util.List;

import org.ki.model.*;
 
public class Mutation {

    private java.util.Random rand = org.ki.util.RandomUtil.RAND;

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
