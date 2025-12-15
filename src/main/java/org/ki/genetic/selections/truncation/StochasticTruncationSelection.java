package org.ki.genetic.selections.truncation;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

import org.ki.genetic.selections.Selection;
import org.ki.model.Chromosome;

public class StochasticTruncationSelection implements Selection {

    private final double topPercentage;
    private final Random rand = new Random();

    public StochasticTruncationSelection(double topPercentage) {
        this.topPercentage = topPercentage;
    }

    @Override
    public Chromosome select(List<Chromosome> population) {

        List<Chromosome> sorted = new ArrayList<>(population);
        sorted.sort(Comparator.comparingDouble(Chromosome::getFitness).reversed());

        int maxIndex = Math.max(1, (int)(population.size() * topPercentage));

        // probabilistic boundary
        int boundary = rand.nextInt(maxIndex);

        return sorted.get(rand.nextInt(boundary + 1));
    }
}
