package org.ki.genetic.selections.tournament;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

import org.ki.genetic.selections.Selection;
import org.ki.model.Chromosome;

public class ProbabilisticTournamentSelection implements Selection {

    private final int k;
    private final double p;
    private final Random rand = new Random();

    public ProbabilisticTournamentSelection(int k, double p) {
        this.k = k;
        this.p = p;
    }

    @Override
    public Chromosome select(List<Chromosome> population) {

        List<Chromosome> tournament = new ArrayList<>();

        for (int i = 0; i < k; i++) {
            tournament.add(population.get(rand.nextInt(population.size())));
        }

        tournament.sort(Comparator.comparingDouble(Chromosome::getFitness).reversed());

        // Best wins with probability p
        if (rand.nextDouble() < p) {
            return tournament.get(0);
        }

        // Otherwise choose a worse competitor
        return tournament.get(rand.nextInt(tournament.size() - 1) + 1);
    }
}
