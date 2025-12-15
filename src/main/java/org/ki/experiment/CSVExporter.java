package org.ki.experiment;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class CSVExporter {

    public static void exportFitnessCurves(
            String filename,
            Map<String, List<Double>> methodToCurve
    ) {
        try (FileWriter fw = new FileWriter(filename)) {

            // Header
            fw.write("Generation");
            for (String key : methodToCurve.keySet()) {
                fw.write("," + key);
            }
            fw.write("\n");

            int generations = methodToCurve.values().iterator().next().size();

            for (int g = 0; g < generations; g++) {
                fw.write(String.valueOf(g));
                for (String key : methodToCurve.keySet()) {
                    fw.write("," + methodToCurve.get(key).get(g));
                }
                fw.write("\n");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void exportSummary(
            String filename,
            String method,
            double avgFinal,
            double stdFinal,
            double avgConv,
            double avgRuntime
    ) {
        try (FileWriter fw = new FileWriter(filename, true)) {

            fw.write(method + ","
                    + avgFinal + ","
                    + stdFinal + ","
                    + avgConv + ","
                    + avgRuntime + "\n");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

