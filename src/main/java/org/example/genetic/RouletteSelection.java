package org.example.genetic;

import org.example.model.Chromosome;

import java.util.List;
import java.util.Random;

public class RouletteSelection implements Selection {

    private Random rand = new Random();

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
