package org.example.genetic;

import org.example.model.Chromosome;

import java.util.*;

public class RankSelection implements Selection {

    private Random rand = new Random();

    @Override
    public Chromosome select(List<Chromosome> population) {
        List<Chromosome> sorted = new ArrayList<>(population);
        sorted.sort(Comparator.comparingDouble(Chromosome::getFitness));

        int n = sorted.size();
        int pick = rand.nextInt(n * (n + 1) / 2);

        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += (i + 1);
            if (sum > pick) return sorted.get(i);
        }

        return sorted.get(n - 1);
    }
}
