package org.ki.experiment;

import java.io.*;
import java.util.*;

public class CSVExporter {
    
    public static void exportFitnessHistory(String filename, Map<String, List<Double>> strategyHistories) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            // Header
            writer.print("Generation");
            for (String strategy : strategyHistories.keySet()) {
                writer.print("," + strategy);
            }
            writer.println();
            
            // Determine max generations
            int maxGenerations = strategyHistories.values().stream()
                .mapToInt(List::size)
                .max().orElse(0);
            
            // Write data rows
            for (int gen = 0; gen < maxGenerations; gen++) {
                writer.print(gen);
                for (List<Double> history : strategyHistories.values()) {
                    if (gen < history.size()) {
                        writer.print("," + history.get(gen));
                    } else {
                        writer.print(",");
                    }
                }
                writer.println();
            }
            
            System.out.println("CSV file written successfully: " + filename);
        } catch (IOException e) {
            System.err.println("Error writing CSV file: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public static void exportDetailedResults(String filename, 
                                            Map<String, List<ExperimentResult>> allResults) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            // Header
            writer.println("Strategy,Run,FinalFitness,ConvergenceGeneration");
            
            // Data
            for (Map.Entry<String, List<ExperimentResult>> entry : allResults.entrySet()) {
                String strategy = entry.getKey();
                List<ExperimentResult> results = entry.getValue();
                
                for (int run = 0; run < results.size(); run++) {
                    ExperimentResult result = results.get(run);
                    writer.printf("%s,%d,%.2f,%d\n", 
                        strategy, 
                        run + 1, 
                        result.getFinalFitness(), 
                        result.getConvergenceGeneration());
                }
            }
            
            System.out.println("Detailed results written successfully: " + filename);
        } catch (IOException e) {
            System.err.println("Error writing detailed results: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
