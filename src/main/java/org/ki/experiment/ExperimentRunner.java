package org.ki.experiment;

import java.util.*;

import org.ki.fitness.FitnessCalculator;
import org.ki.genetic.*;
import org.ki.model.*;

public class ExperimentRunner {

    private static final int POPULATION_SIZE = 100;
    private static final int GENERATIONS = 100;
    private static final int TOTAL_SLOTS = 30;

    // ----- Data (you can later replace this with real data) -----
    private List<Professor> professors = new ArrayList<>();
    private List<Room> rooms = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();

    private FitnessCalculator fitnessCalculator = new FitnessCalculator();
    private Selection selection = new TournamentSelection(); // <-- CHANGE THIS
    private Crossover crossover = new Crossover();
    private Mutation mutation = new Mutation();

    // ------------------------------------------------------------
    
    public void setSelection(Selection selection) {
        this.selection = selection;
    }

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
    
    public ExperimentResult runWithMetrics() {
        initializeDummyData();
        
        Population population = createInitialPopulation();
        evaluatePopulation(population);
        
        List<Double> fitnessHistory = new ArrayList<>();
        
        for (int g = 0; g < GENERATIONS; g++) {
            Population newPopulation = new Population();
            
            // elitism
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
            
            fitnessHistory.add(population.getFittest().getFitness());
        }
        
        return new ExperimentResult(
            population.getFittest().getFitness(),
            detectConvergence(fitnessHistory),
            fitnessHistory
        );
    }
    
    private int detectConvergence(List<Double> history) {
        // Convergence = 10 generations with no improvement > 0.1%
        if (history.size() < 10) return history.size();
        
        for (int i = 10; i < history.size(); i++) {
            double improvement = Math.abs(history.get(i) - history.get(i - 10));
            double relativeImprovement = improvement / (Math.abs(history.get(i - 10)) + 0.001);
            if (relativeImprovement < 0.001) {
                return i;
            }
        }
        return history.size();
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
        // use centralized Random for reproducibility
        java.util.Random rand = org.ki.util.RandomUtil.RAND;
        Professor p = course.getAllowedProfessors()
            .get(rand.nextInt(course.getAllowedProfessors().size()));
        Room r = rooms.get(rand.nextInt(rooms.size()));
        int slot = rand.nextInt(TOTAL_SLOTS);

        return new Event(course, p, r, slot);
    }


    private List<Event> cloneAndRandomizeEvents(List<Event> baseEvents) {
        java.util.Random rand = org.ki.util.RandomUtil.RAND;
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
        // Create 10 professors with varied preferred and forbidden slots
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

        // Create 10 rooms with 5 different types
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

        // Create 12 courses; total events per week should sum to 21
        courses.add(new Course("Mathematik 1", "normal",
            List.of(professors.get(0), professors.get(1)), 2)); // 2
        courses.add(new Course("Informatik 1", "lab",
            List.of(professors.get(2), professors.get(3)), 2)); // 2
        courses.add(new Course("Chemie Praktikum", "chemistry",
            List.of(professors.get(4)), 1)); // 1
        courses.add(new Course("Physik", "normal",
            List.of(professors.get(5), professors.get(6)), 2)); // 2
        courses.add(new Course("Statistik", "normal",
            List.of(professors.get(0), professors.get(2)), 1)); // 1
        courses.add(new Course("Algorithmik", "seminar",
            List.of(professors.get(3), professors.get(7)), 2)); // 2
        courses.add(new Course("Datenbanken", "seminar",
            List.of(professors.get(1), professors.get(8)), 1)); // 1
        courses.add(new Course("Betriebswirtschaft", "auditorium",
            List.of(professors.get(9)), 2)); // 2
        courses.add(new Course("Software Engineering", "normal",
            List.of(professors.get(5), professors.get(7)), 1)); //1
        courses.add(new Course("Netzwerke", "lab",
            List.of(professors.get(2), professors.get(6)), 2)); //2
        courses.add(new Course("Maschinelles Lernen", "seminar",
            List.of(professors.get(8), professors.get(4)), 2)); //2
        courses.add(new Course("Optimierung", "normal",
            List.of(professors.get(9), professors.get(0)), 1)); //1

        // Total events: 2+2+1+2+1+2+1+2+1+2+2+1 = 19? adjust last course to 3 events to reach 21
        // Increase "Optimierung" to 3 events
        courses.set(courses.size() - 1, new Course("Optimierung", "normal",
            List.of(professors.get(9), professors.get(0)), 3)); //3

        // Now total events: 21
    }
}
