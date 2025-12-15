package org.ki.experiment;

import java.util.*;

import org.ki.fitness.FitnessCalculator;
import org.ki.genetic.*;
import org.ki.genetic.selections.Selection;
import org.ki.model.*;
import org.ki.util.RandomUtil;

public class ExperimentRunner {

    private static final int POPULATION_SIZE = 100;
    private static final int MAX_GENERATIONS = 200_000;
    private static final int TOTAL_SLOTS = 30;

    private static final int CONVERGENCE_WINDOW = 200; // 200 gens no improvement

    private List<Professor> professors = new ArrayList<>();
    private List<Room> rooms = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();

    private final FitnessCalculator fitnessCalculator = new FitnessCalculator();
    private final Crossover crossover = new Crossover();
    private final Mutation mutation = new Mutation();

    private Selection selection;

    public void setSelection(Selection selection) {
        this.selection = selection;
    }

    // =====================================================
    // =============== MAIN EXPERIMENT METHOD ==============
    // =====================================================
    public ExperimentResult runWithMetrics() {

        long startTime = System.currentTimeMillis();

        initializeDummyData();  // your real data later

        Population population = createInitialPopulation();
        evaluatePopulation(population);

        List<Double> bestHistory = new ArrayList<>();
        List<Double> avgHistory = new ArrayList<>();

        double bestEver = Double.NEGATIVE_INFINITY;
        int convergenceGen = MAX_GENERATIONS;

        for (int gen = 0; gen < MAX_GENERATIONS; gen++) {

            double currentBest = population.getFittest().getFitness();
            double currentAvg = population.getAverageFitness();

            bestHistory.add(currentBest);
            avgHistory.add(currentAvg);

            if (gen % 1000 == 0) {
                System.out.println("Gen " + gen +
                        " | Best = " + currentBest +
                        " | Avg = " + currentAvg);
            }

            // Update global best
            if (currentBest > bestEver) {
                bestEver = currentBest;
                convergenceGen = gen;
            }

            // === CREATE NEXT GENERATION ===
            Population next = new Population();

            // Elitism: best individual survives
            next.add(population.getFittest().cloneChromosome());

            while (next.size() < POPULATION_SIZE) {

                Chromosome parent1 = selection.select(population.getIndividuals());
                Chromosome parent2 = selection.select(population.getIndividuals());

                Chromosome[] children = crossover.crossover(parent1, parent2);

                mutation.mutate(children[0], professors, rooms, TOTAL_SLOTS);
                if (next.size() + 1 < POPULATION_SIZE)
                    mutation.mutate(children[1], professors, rooms, TOTAL_SLOTS);

                next.add(children[0]);
                if (next.size() < POPULATION_SIZE) {
                    next.add(children[1]);
                }
            }

            evaluatePopulation(next);
            population = next;

        }

        long elapsed = System.currentTimeMillis() - startTime;

        return new ExperimentResult(
                bestHistory,
                avgHistory,
                population.getFittest().getFitness(),
                bestEver,
                convergenceGen,
                elapsed
        );
    }

    // =====================================================
    // =============== CONVERGENCE CHECK ==================
    // =====================================================
    private boolean noImprovement(List<Double> history, int window) {
        int size = history.size();
        if (size <= window) return false;

        double oldFitness = history.get(size - window - 1);
        double newFitness = history.get(size - 1);

        return Math.abs(newFitness - oldFitness) < 0.0001;
    }

    // =====================================================
    // =================== EVALUATION ======================
    // =====================================================
    private void evaluatePopulation(Population population) {
        for (Chromosome c : population.getIndividuals()) {
            double fitness = fitnessCalculator.calculateFitness(c);
            c.setFitness(fitness);
        }
    }

    // =====================================================
    // ========= POPULATION + EVENT INITIALIZATION =========
    // =====================================================
    private Population createInitialPopulation() {

        List<Chromosome> individuals = new ArrayList<>();

        List<Event> baseEventList = new ArrayList<>();

        for (Course c : courses) {
            for (int i = 0; i < c.getEventsPerWeek(); i++) {
                baseEventList.add(makeRandomEventForCourse(c));
            }
        }

        for (int i = 0; i < POPULATION_SIZE; i++) {
            List<Event> clonedEvents = cloneAndRandomizeEvents(baseEventList);
            individuals.add(new Chromosome(clonedEvents));
        }

        return new Population(individuals);
    }

    private Event makeRandomEventForCourse(Course course) {
        Random rand = RandomUtil.RAND;

        Professor p = course.getAllowedProfessors()
                .get(rand.nextInt(course.getAllowedProfessors().size()));
        Room r = rooms.get(rand.nextInt(rooms.size()));
        int slot = rand.nextInt(TOTAL_SLOTS);

        return new Event(course, p, r, slot);
    }

    private List<Event> cloneAndRandomizeEvents(List<Event> baseEvents) {
        Random rand = RandomUtil.RAND;
        List<Event> cloned = new ArrayList<>();

        for (Event e : baseEvents) {
            cloned.add(new Event(
                    e.getCourse(),
                    e.getCourse().getAllowedProfessors()
                            .get(rand.nextInt(e.getCourse().getAllowedProfessors().size())),
                    rooms.get(rand.nextInt(rooms.size())),
                    rand.nextInt(TOTAL_SLOTS)
            ));
        }

        return cloned;
    }

    // =====================================================
    // =============== DATA INITIALIZATION =================
    // =====================================================
    private void initializeDummyData() {
        professors.clear();
        rooms.clear();
        courses.clear();

        professors.add(new Professor("Prof. A", List.of(0, 1, 6), List.of(29)));
        professors.add(new Professor("Prof. B", List.of(2, 3, 8), List.of(0)));
        professors.add(new Professor("Prof. C", List.of(4, 5, 10), List.of(1)));
        professors.add(new Professor("Prof. D", List.of(6, 7, 12), List.of(2)));
        professors.add(new Professor("Prof. E", List.of(8, 9, 14), List.of(3)));
        professors.add(new Professor("Prof. F", List.of(10, 11, 16), List.of(4)));
        professors.add(new Professor("Prof. G", List.of(12, 13, 18), List.of(5)));
        professors.add(new Professor("Prof. H", List.of(14, 15, 20), List.of(6)));
        professors.add(new Professor("Prof. I", List.of(16, 17, 22), List.of(7)));
        professors.add(new Professor("Prof. J", List.of(18, 19, 24), List.of(8)));

        rooms.add(new Room(0, "normal"));
        rooms.add(new Room(1, "normal"));
        rooms.add(new Room(2, "seminar"));
        rooms.add(new Room(3, "seminar"));
        rooms.add(new Room(4, "lab"));
        rooms.add(new Room(5, "lab"));
        rooms.add(new Room(6, "auditorium"));
        rooms.add(new Room(7, "auditorium"));
        rooms.add(new Room(8, "chemistry"));
        rooms.add(new Room(9, "chemistry"));

        courses.add(new Course("Mathematik 1", "normal",
                List.of(professors.get(0), professors.get(1)), 2));
        courses.add(new Course("Informatik 1", "lab",
                List.of(professors.get(2), professors.get(3)), 2));
        courses.add(new Course("Chemie Praktikum", "chemistry",
                List.of(professors.get(4)), 1));
        courses.add(new Course("Physik", "normal",
                List.of(professors.get(5), professors.get(6)), 2));
        courses.add(new Course("Statistik", "normal",
                List.of(professors.get(0), professors.get(2)), 1));
        courses.add(new Course("Algorithmik", "seminar",
                List.of(professors.get(3), professors.get(7)), 2));
        courses.add(new Course("Datenbanken", "seminar",
                List.of(professors.get(1), professors.get(8)), 1));
        courses.add(new Course("BWL", "auditorium",
                List.of(professors.get(9)), 2));
        courses.add(new Course("Software Engineering", "normal",
                List.of(professors.get(5), professors.get(7)), 1));
        courses.add(new Course("Netzwerke", "lab",
                List.of(professors.get(2), professors.get(6)), 2));
        courses.add(new Course("Machine Learning", "seminar",
                List.of(professors.get(8), professors.get(4)), 2));
        courses.add(new Course("Optimierung", "normal",
                List.of(professors.get(9), professors.get(0)), 3));
    }
}
