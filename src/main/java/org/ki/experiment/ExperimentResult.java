package org.ki.experiment;

import java.util.List;

public class ExperimentResult {
    private double finalFitness;
    private int convergenceGeneration;
    private List<Double> fitnessHistory;
    
    public ExperimentResult(double finalFitness, int convergenceGeneration, List<Double> fitnessHistory) {
        this.finalFitness = finalFitness;
        this.convergenceGeneration = convergenceGeneration;
        this.fitnessHistory = fitnessHistory;
    }
    
    public double getFinalFitness() { 
        return finalFitness; 
    }
    
    public int getConvergenceGeneration() { 
        return convergenceGeneration; 
    }
    
    public List<Double> getFitnessHistory() { 
        return fitnessHistory; 
    }
}
