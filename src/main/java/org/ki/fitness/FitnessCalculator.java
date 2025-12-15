package org.ki.fitness;

import java.util.*;

import org.ki.model.*;

public class FitnessCalculator {

    public double calculateFitness(Chromosome chromosome) {
        double fitness = 0;

        fitness -= roomConflicts(chromosome) * 100;
        fitness -= professorConflicts(chromosome) * 100;
        fitness -= wrongRoomTypes(chromosome) * 50;

        fitness += preferredSlotBonus(chromosome);
        fitness -= forbiddenSlotPenalty(chromosome);
        
        // Workload penalty for fair distribution of teaching load
        fitness -= workloadPenalty(chromosome) * 3;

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

    private double workloadPenalty(Chromosome c) {
        // Count events per professor
        Map<String, Integer> workload = new HashMap<>();
        for (Event e : c.getEvents()) {
            String profName = e.getProfessor().getName();
            workload.put(profName, workload.getOrDefault(profName, 0) + 1);
        }
        
        // Calculate average load
        double totalEvents = c.getEvents().size();
        int totalProfs = workload.size();
        if (totalProfs == 0) return 0;
        
        double avgLoad = totalEvents / totalProfs;
        
        // Sum deviations
        double totalDeviation = 0;
        for (int count : workload.values()) {
            totalDeviation += Math.abs(count - avgLoad);
        }
        
        return totalDeviation;
    }
}
