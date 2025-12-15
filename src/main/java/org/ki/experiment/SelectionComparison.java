package org.ki.experiment;

import java.util.*;

import org.ki.genetic.*;
import org.ki.util.RandomUtil;

public class SelectionComparison {
    
    private static final int RUNS_PER_STRATEGY = 10;
    
    public void runComparison() {
        Map<String, Selection> strategies = new LinkedHashMap<>();
        strategies.put("Tournament_k3", new TournamentSelection(3));
        strategies.put("Tournament_k5", new TournamentSelection(5));
        strategies.put("RouletteWheel", new RouletteSelection());
        strategies.put("RankBased", new RankSelection());
        
        Map<String, List<Double>> allFitnessHistories = new LinkedHashMap<>();
        
        for (Map.Entry<String, Selection> entry : strategies.entrySet()) {
            String strategyName = entry.getKey();
            Selection strategy = entry.getValue();
            
            System.out.println("\n=== Testing: " + strategyName + " ===");
            
            List<Double> finalFitnesses = new ArrayList<>();
            List<Integer> convergenceGenerations = new ArrayList<>();
            List<Double> avgFitnessHistory = new ArrayList<>();
            
            for (int run = 0; run < RUNS_PER_STRATEGY; run++) {
                // Set seed for reproducibility
                RandomUtil.RAND.setSeed(42 + run);
                
                ExperimentRunner runner = new ExperimentRunner();
                runner.setSelection(strategy);
                
                ExperimentResult result = runner.runWithMetrics();
                
                finalFitnesses.add(result.getFinalFitness());
                convergenceGenerations.add(result.getConvergenceGeneration());
                
                // Accumulate fitness history for averaging
                if (avgFitnessHistory.isEmpty()) {
                    avgFitnessHistory.addAll(result.getFitnessHistory());
                } else {
                    for (int i = 0; i < result.getFitnessHistory().size(); i++) {
                        avgFitnessHistory.set(i, avgFitnessHistory.get(i) + result.getFitnessHistory().get(i));
                    }
                }
                
                System.out.print(".");
            }
            System.out.println();
            
            // Average the fitness history
            for (int i = 0; i < avgFitnessHistory.size(); i++) {
                avgFitnessHistory.set(i, avgFitnessHistory.get(i) / RUNS_PER_STRATEGY);
            }
            allFitnessHistories.put(strategyName, new ArrayList<>(avgFitnessHistory));
            
            // Calculate statistics
            double avgFitness = finalFitnesses.stream().mapToDouble(d -> d).average().orElse(0);
            double stdDev = calculateStdDev(finalFitnesses, avgFitness);
            double avgConvergence = convergenceGenerations.stream().mapToInt(i -> i).average().orElse(0);
            
            System.out.printf("Average Final Fitness: %.2f (±%.2f)\n", avgFitness, stdDev);
            System.out.printf("Average Convergence Generation: %.1f\n", avgConvergence);
            System.out.printf("Best Fitness Achieved: %.2f\n", 
                finalFitnesses.stream().mapToDouble(d -> d).max().orElse(0));
            System.out.printf("Worst Fitness Achieved: %.2f\n", 
                finalFitnesses.stream().mapToDouble(d -> d).min().orElse(0));
        }
        
        // Export results to CSV
        System.out.println("\n=== Exporting Results to CSV ===");
        CSVExporter.exportFitnessHistory("fitness_comparison.csv", allFitnessHistories);
        System.out.println("Results exported to: fitness_comparison.csv");
    }
    
    private double calculateStdDev(List<Double> values, double mean) {
        if (values.isEmpty()) return 0;
        double variance = values.stream()
            .mapToDouble(v -> Math.pow(v - mean, 2))
            .average().orElse(0);
        return Math.sqrt(variance);
    }
    
    public static void main(String[] args) {
        SelectionComparison comparison = new SelectionComparison();
        comparison.runComparison();
    }
}
