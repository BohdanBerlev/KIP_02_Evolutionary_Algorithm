package org.ki;

import org.ki.experiment.ExperimentRunner;
import org.ki.experiment.SelectionComparison;
import org.ki.genetic.TournamentSelection;
import org.ki.genetic.RouletteSelection;
import org.ki.genetic.RankSelection;

/**
 * Main entrypoint with simple comment/uncomment switches.
 *
 * To choose what to run, open this file and UNCOMMENT exactly one of the
 * three run lines in main():
 *
 * 1) Run the Comparison Suite (SelectionComparison):
 *      // new SelectionComparison().runComparison();
 *
 * 2) Run the default ExperimentRunner (uses built-in selection):
 *      // new ExperimentRunner().run();
 *
 * 3) Run ExperimentRunner with a specific selection (example Tournament k=3):
 *      // ExperimentRunner r = new ExperimentRunner();
 *      // r.setSelection(new TournamentSelection(3));
 *      // r.run();
 *
 */
public class Main {
    public static void main(String[] args) {

        // === UNCOMMENT ONE of the following blocks ===

        // 1) Comparison suite (uncomment to run)
         new SelectionComparison().runComparison();

        // 2) Default single experiment (uncomment to run)
        // new ExperimentRunner().run();

        // 3) Single experiment with explicit selection (example: Tournament k=3)
        // ExperimentRunner r = new ExperimentRunner();
        // r.setSelection(new TournamentSelection(3));
        // r.run();

      
    }
}