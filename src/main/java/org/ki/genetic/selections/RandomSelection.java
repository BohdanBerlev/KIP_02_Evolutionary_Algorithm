package org.ki.genetic.selections;

import java.util.List;
import java.util.Random;
import org.ki.model.Chromosome;

public class RandomSelection implements Selection {

    private final Random rand = new Random();

    @Override
    public Chromosome select(List<Chromosome> population) {
        return population.get(rand.nextInt(population.size()));
    }
}
