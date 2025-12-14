package org.example.genetic;

import org.example.model.Chromosome;
import java.util.List;

public interface Selection {
    Chromosome select(List<Chromosome> population);
}
