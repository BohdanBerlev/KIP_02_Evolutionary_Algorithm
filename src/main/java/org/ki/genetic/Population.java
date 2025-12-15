package org.ki.genetic;

import java.util.ArrayList;
import java.util.List;

import org.ki.model.Chromosome;

public class Population {

    private List<Chromosome> individuals = new ArrayList<>();

    public Population() {}

    public Population(List<Chromosome> individuals) {
        this.individuals = individuals;
    }

    public List<Chromosome> getIndividuals() {
        return individuals;
    }

    public void add(Chromosome c) {
        individuals.add(c);
    }

    public int size() {
        return individuals.size();
    }

    public Chromosome getFittest() {
        Chromosome best = individuals.get(0);
        for (Chromosome c : individuals) {
            if (c.getFitness() > best.getFitness()) {
                best = c;
            }
        }
        return best;
    }

    public double getAverageFitness() {
        if (individuals.isEmpty()) return 0;

        double sum = 0;
        for (Chromosome c : individuals) {
            sum += c.getFitness();
        }
        return sum / individuals.size();
    }

}
