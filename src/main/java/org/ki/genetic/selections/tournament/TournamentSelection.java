package org.ki.genetic.selections.tournament;

import java.util.List;

import org.ki.genetic.selections.Selection;
import org.ki.model.Chromosome;

public class TournamentSelection implements Selection {

    private int k = 3;
    private java.util.Random rand = org.ki.util.RandomUtil.RAND;

    public TournamentSelection() {
        this(3);
    }

    public TournamentSelection(int tournamentSize) {
        this.k = tournamentSize;
    }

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
