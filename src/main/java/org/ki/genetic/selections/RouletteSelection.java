package org.ki.genetic.selections;

import java.util.List;

import org.ki.model.Chromosome;
 

public class RouletteSelection implements Selection {

    private java.util.Random rand = org.ki.util.RandomUtil.RAND;

    @Override
    public Chromosome select(List<Chromosome> population) {
        double totalFitness = population.stream().mapToDouble(Chromosome::getFitness).sum();
        double pick = rand.nextDouble() * totalFitness;
        double current = 0;

        for (Chromosome c : population) {
            current += c.getFitness();
            if (current >= pick) {
                return c;
            }
        }
        return population.get(population.size() - 1);
    }
}
