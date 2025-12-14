package org.example.experiment;

import org.example.fitness.FitnessCalculator;
import org.example.genetic.*;
import org.example.model.*;

import java.util.*;

public class ExperimentRunner {

    private static final int POPULATION_SIZE = 100;
    private static final int GENERATIONS = 100;
    private static final int TOTAL_SLOTS = 30;

    // ----- Data (you can later replace this with real data) -----
    private List<Professor> professors = new ArrayList<>();
    private List<Room> rooms = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();

    private FitnessCalculator fitnessCalculator = new FitnessCalculator();
    private Selection selection = new TournamentSelection(); // <-- YOU CAN CHANGE THIS
    private Crossover crossover = new Crossover();
    private Mutation mutation = new Mutation();

    // ------------------------------------------------------------

    public void run() {

        System.out.println("=== Running Genetic Algorithm Experiment ===");

        initializeDummyData(); // temporary placeholder

        Population population = createInitialPopulation();

        evaluatePopulation(population);

        for (int g = 0; g < GENERATIONS; g++) {

            Population newPopulation = new Population();

            // elitism (optional)
            Chromosome elite = population.getFittest();
            newPopulation.add(elite.cloneChromosome());

            // create new population
            while (newPopulation.size() < POPULATION_SIZE) {

                Chromosome parent1 = selection.select(population.getIndividuals());
                Chromosome parent2 = selection.select(population.getIndividuals());

                Chromosome[] children = crossover.crossover(parent1, parent2);

                mutation.mutate(children[0], professors, rooms, TOTAL_SLOTS);
                mutation.mutate(children[1], professors, rooms, TOTAL_SLOTS);

                newPopulation.add(children[0]);
                newPopulation.add(children[1]);
            }

            evaluatePopulation(newPopulation);

            population = newPopulation;

            // print best fitness each generation
            System.out.println("Generation " + g +
                    " | Best Fitness = " + population.getFittest().getFitness());
        }

        System.out.println("=== Experiment Finished ===");
        System.out.println("Best final solution fitness: "
                + population.getFittest().getFitness());
    }



    // ----------------------- Helpers -----------------------

    private void evaluatePopulation(Population population) {
        for (Chromosome c : population.getIndividuals()) {
            double fitness = fitnessCalculator.calculateFitness(c);
            c.setFitness(fitness);
        }
    }


    private Population createInitialPopulation() {

        List<Chromosome> individuals = new ArrayList<>();

        // Create EVENTS for each course
        List<Event> baseEventList = new ArrayList<>();
        for (Course c : courses) {
            for (int i = 0; i < c.getEventsPerWeek(); i++) {
                baseEventList.add(makeRandomEventForCourse(c));
            }
        }

        // Duplicate & randomize for each chromosome
        for (int i = 0; i < POPULATION_SIZE; i++) {
            List<Event> clonedEvents = cloneAndRandomizeEvents(baseEventList);
            individuals.add(new Chromosome(clonedEvents));
        }

        return new Population(individuals);
    }


    private Event makeRandomEventForCourse(Course course) {
        Random rand = new Random();
        Professor p = course.getAllowedProfessors()
                .get(rand.nextInt(course.getAllowedProfessors().size()));
        Room r = rooms.get(rand.nextInt(rooms.size()));
        int slot = rand.nextInt(TOTAL_SLOTS);

        return new Event(course, p, r, slot);
    }


    private List<Event> cloneAndRandomizeEvents(List<Event> baseEvents) {
        Random rand = new Random();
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


    // -------------------------------------------------------

    // TEMPORARY DUMMY DATA (replace later with your real data)
    private void initializeDummyData() {

        professors.add(new Professor("Dr. A",
                List.of(5, 6, 7), List.of(0, 1)));

        professors.add(new Professor("Dr. B",
                List.of(10, 11, 12), List.of(20)));

        rooms.add(new Room(0, "normal"));
        rooms.add(new Room(1, "normal"));
        rooms.add(new Room(2, "lab"));
        rooms.add(new Room(3, "lab"));

        courses.add(new Course("Mathematik 1", "normal",
                List.of(professors.get(0), professors.get(1)), 2));

        courses.add(new Course("Informatik 1", "lab",
                List.of(professors.get(1)), 1));

        courses.add(new Course("Statistik", "normal",
                List.of(professors.get(0)), 1));
    }
}
