package org.example.genetic;

import org.example.model.Chromosome;

import java.util.List;
import java.util.Random;

public class TournamentSelection implements Selection {

    private int k = 3;
    private Random rand = new Random();

    @Override
    public Chromosome select(List<Chromosome> population) {
        Chromosome best = null;

        for (int i = 0; i < k; i++) {
            Chromosome candidate = population.get(rand.nextInt(population.size()));
            if (best == null || candidate.getFitness() > best.getFitness()) {
                best = candidate;
            }
        }
        return best;
    }
}
