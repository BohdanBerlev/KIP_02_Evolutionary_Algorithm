package org.ki.genetic.selections;

import java.util.List;

import org.ki.model.Chromosome;

public interface Selection {
    Chromosome select(List<Chromosome> population);
}
