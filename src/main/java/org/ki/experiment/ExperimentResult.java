package org.ki.experiment;

import java.util.List;

public class ExperimentResult {

    private final List<Double> bestFitnessHistory;
    private final List<Double> avgFitnessHistory;
    private final double finalFitness;
    private final double bestEver;
    private final int convergenceGeneration;
    private final long runtimeMillis;

    public ExperimentResult(
            List<Double> bestFitnessHistory,
            List<Double> avgFitnessHistory,
            double finalFitness,
            double bestEver,
            int convergenceGeneration,
            long runtimeMillis
    ) {
        this.bestFitnessHistory = bestFitnessHistory;
        this.avgFitnessHistory = avgFitnessHistory;
        this.finalFitness = finalFitness;
        this.bestEver = bestEver;
        this.convergenceGeneration = convergenceGeneration;
        this.runtimeMillis = runtimeMillis;
    }

    public List<Double> getBestFitnessHistory() { return bestFitnessHistory; }
    public List<Double> getAvgFitnessHistory() { return avgFitnessHistory; }
    public double getFinalFitness() { return finalFitness; }
    public double getBestEver() { return bestEver; }
    public int getConvergenceGeneration() { return convergenceGeneration; }
    public long getRuntimeMillis() { return runtimeMillis; }
}
