package org.example.fitness;

import org.example.model.*;

import java.util.*;

public class FitnessCalculator {

    public double calculateFitness(Chromosome chromosome) {
        double fitness = 0;

        fitness -= roomConflicts(chromosome) * 100;
        fitness -= professorConflicts(chromosome) * 100;
        fitness -= wrongRoomTypes(chromosome) * 50;

        fitness += preferredSlotBonus(chromosome);
        fitness -= forbiddenSlotPenalty(chromosome);

        return fitness;
    }

    private int roomConflicts(Chromosome c) {
        Map<String, Integer> map = new HashMap<>();
        int conflicts = 0;

        for (Event e : c.getEvents()) {
            String key = e.getRoom().getId() + "-" + e.getSlot();
            map.put(key, map.getOrDefault(key, 0) + 1);
        }

        for (int count : map.values()) {
            if (count > 1) conflicts += (count - 1);
        }

        return conflicts;
    }

    private int professorConflicts(Chromosome c) {
        Map<String, Integer> map = new HashMap<>();
        int conflicts = 0;

        for (Event e : c.getEvents()) {
            String key = e.getProfessor().getName() + "-" + e.getSlot();
            map.put(key, map.getOrDefault(key, 0) + 1);
        }

        for (int count : map.values()) {
            if (count > 1) conflicts += (count - 1);
        }

        return conflicts;
    }

    private int wrongRoomTypes(Chromosome c) {
        int count = 0;
        for (Event e : c.getEvents()) {
            if (!e.getRoom().getType().equals(e.getCourse().getRequiredRoomType())) {
                count++;
            }
        }
        return count;
    }

    private double preferredSlotBonus(Chromosome c) {
        double score = 0;
        for (Event e : c.getEvents()) {
            if (e.getProfessor().getPreferredSlots().contains(e.getSlot())) {
                score += 5;
            }
        }
        return score;
    }

    private double forbiddenSlotPenalty(Chromosome c) {
        double score = 0;
        for (Event e : c.getEvents()) {
            if (e.getProfessor().getForbiddenSlots().contains(e.getSlot())) {
                score += 10;
            }
        }
        return score;
    }
}
