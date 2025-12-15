package org.ki.experiment;

import org.ki.genetic.selections.*;
import org.ki.genetic.selections.tournament.*;
import org.ki.genetic.selections.truncation.*;
import org.ki.util.RandomUtil;

import java.util.*;

public class SelectionComparison {

    private static final int RUNS_PER_METHOD = 10;

    public void run() {

        Map<String, Selection> methods = Map.of(
                "Tournament_k2", new TournamentSelection(2),
                "Tournament_k3", new TournamentSelection(3),
                "Tournament_k5", new TournamentSelection(5),
                "Roulette", new RouletteSelection(),
                "RankBased", new RankSelection(),
                "DeterministicTrunc30", new DeterministicTruncationSelection(0.30),
                "StochasticTrunc30", new StochasticTruncationSelection(0.30),
                "Random", new RandomSelection()
        );

        Map<String, List<Double>> curvesBest = new LinkedHashMap<>();
        Map<String, List<Double>> curvesAvg = new LinkedHashMap<>();

        String summaryFile = "summary_results.csv";
        clearFile(summaryFile);

        for (var entry : methods.entrySet()) {

            String name = entry.getKey();
            Selection method = entry.getValue();

            System.out.println("\n=== " + name + " ===");

            List<Double> finalFitnesses = new ArrayList<>();
            List<Integer> convergenceValues = new ArrayList<>();
            List<Long> runtimes = new ArrayList<>();

            List<Double> avgBestCurve = null;

            for (int run = 0; run < RUNS_PER_METHOD; run++) {

                RandomUtil.RAND.setSeed(100 + run);

                ExperimentRunner runner = new ExperimentRunner();
                runner.setSelection(method);

                ExperimentResult res = runner.runWithMetrics();

                finalFitnesses.add(res.getFinalFitness());
                convergenceValues.add(res.getConvergenceGeneration());
                runtimes.add(res.getRuntimeMillis());

                if (avgBestCurve == null) {
                    avgBestCurve = new ArrayList<>(res.getBestFitnessHistory());
                } else {
                    for (int i = 0; i < res.getBestFitnessHistory().size(); i++) {
                        avgBestCurve.set(i, avgBestCurve.get(i) + res.getBestFitnessHistory().get(i));
                    }
                }
            }

            // average curves
            for (int i = 0; i < avgBestCurve.size(); i++)
                avgBestCurve.set(i, avgBestCurve.get(i) / RUNS_PER_METHOD);

            curvesBest.put(name, avgBestCurve);

            // compute statistics
            double avgFinal = average(finalFitnesses);
            double stdFinal = stdDev(finalFitnesses, avgFinal);
            double avgConv = average(convergenceValues);
            double avgRuntime = averageLong(runtimes);

            CSVExporter.exportSummary(summaryFile, name, avgFinal, stdFinal, avgConv, avgRuntime);

            System.out.printf("Final Avg Fitness: %.2f (± %.2f)\n", avgFinal, stdFinal);
            System.out.printf("Avg Convergence: %.0f generations\n", avgConv);
            System.out.printf("Avg Runtime: %.0f ms\n", avgRuntime);
        }

        CSVExporter.exportFitnessCurves("fitness_best.csv", curvesBest);
        System.out.println("\n=== Export Completed ===");
    }

    private void clearFile(String file) {
        try (var fw = new java.io.FileWriter(file, false)) {
            fw.write("Method,AvgFinal,StdDevFinal,AvgConv,AvgRuntime\n");
        } catch (Exception ignored) {}
    }

    private double average(Collection<? extends Number> list) {
        return list.stream().mapToDouble(Number::doubleValue).average().orElse(0);
    }

    private double averageLong(Collection<Long> list) {
        return list.stream().mapToLong(Long::longValue).average().orElse(0);
    }

    private double stdDev(List<Double> list, double mean) {
        return Math.sqrt(list.stream()
                .mapToDouble(v -> (v - mean) * (v - mean))
                .average().orElse(0));
    }

    public static void main(String[] args) {
        new SelectionComparison().run();
    }
}
