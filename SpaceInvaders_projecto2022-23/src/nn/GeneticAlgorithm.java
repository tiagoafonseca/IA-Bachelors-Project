package nn;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Random;

import space.Commons;
import space.SpaceInvaders;

//import space.sprite.Alien;

public class GeneticAlgorithm {

	private static final int POPULATION_SIZE = 10;
	private static final int NUM_GENERATIONS = 10;
	private static final double MUTATION_RATE = 0.01;
	private static final int BOARD_SIZE = 8;
	private static Random random = new Random();


	public GeneticAlgorithm() {
		// Initialize the population
		SimpleFeedforwardNeuralNetwork[] population = new SimpleFeedforwardNeuralNetwork[POPULATION_SIZE];
		;
		for (int i = 0; i < POPULATION_SIZE; i++) {
			population[i] = new SimpleFeedforwardNeuralNetwork(Commons.STATE_SIZE, 10, 4);
		}

		// Evolve the population for a fixed number of generations
		for (int i = 0; i < NUM_GENERATIONS; i++) {
			// Sort the population by fitness
			Arrays.sort(population);
			// Print the best solution of this generation
			System.out.println("Generation " + i + ": " + population[0] + " " + population[0].getFitnessOnNN());
			// Check if we have found a solution
			if (population[0].getFitnessOnNN() == 0) {
				break;
			}
			// Create the next generation
			SimpleFeedforwardNeuralNetwork[] newPopulation = new SimpleFeedforwardNeuralNetwork[POPULATION_SIZE];
			for (int j = 0; j < POPULATION_SIZE; j++) {
				// Select two parents from the population
				SimpleFeedforwardNeuralNetwork parent1 = selectParent(population);
				SimpleFeedforwardNeuralNetwork parent2 = selectParent(population);
				// Crossover the parents to create a new child
				SimpleFeedforwardNeuralNetwork child = crossover(parent1, parent2);
				// Mutate the child
				mutate(child);
				// Add the child to the new population
				newPopulation[j] = child;

			}
//			Arrays.sort(newPopulation);
			// Replace the old population with the new population
			population = newPopulation;
		}

		// Print the best solution we found
		Arrays.sort(population);
		System.out.println("Best solution found: " + population[0] + " " + population[0].getFitnessOnNN());
		SpaceInvaders.showControllerPlaying(population[0], BOARD_SIZE);
	}

	// Select a parent from the population using tournament selection
	private SimpleFeedforwardNeuralNetwork selectParent(SimpleFeedforwardNeuralNetwork[] population) {
		ArrayList<SimpleFeedforwardNeuralNetwork> tournament = new ArrayList<>();
		for (int i = 0; i < 10; i++) {
			tournament.add(population[random.nextInt(population.length)]);
		}
		Collections.sort(tournament);
		return tournament.get(0);
	}

	// Crossover two parents to create a new child
	private SimpleFeedforwardNeuralNetwork crossover(SimpleFeedforwardNeuralNetwork parent1,
			SimpleFeedforwardNeuralNetwork parent2) {

//		SimpleFeedforwardNeuralNetwork child2 = new SimpleFeedforwardNeuralNetwork(Commons.STATE_SIZE, 10, 4);
//		int crossoverPoint = 1;

		double[] child1Vector = new double[parent1.getChromossomeSize()];
		for (int i = 0; i < parent1.getChromossomeSize(); i++) {
			if (Math.random() < 0.5) {
				child1Vector[i] = parent1.getChromossome()[i];
			} else {
				child1Vector[i] = parent2.getChromossome()[i];
			}
		}
		SimpleFeedforwardNeuralNetwork child = new SimpleFeedforwardNeuralNetwork(Commons.STATE_SIZE, 10, 4,
				child1Vector);
		return child;
	}

	// Mutate a nn by randomly changing one of its positions - meter valores
	// aleatorios no vetor hidden
	private void mutate(SimpleFeedforwardNeuralNetwork nn) {
		double[] nnHidden = nn.getOutputBaises();
		for (int i = 0; i < nnHidden.length; i++) {
			if (random.nextDouble() < MUTATION_RATE) {
				nnHidden[i] = random.nextDouble();
			}
		}
	}

}