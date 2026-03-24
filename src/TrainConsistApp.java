/**
 * -------------------------------------------------------
 * Train Consist Management App
 * Use Case 5: Preserve Insertion Order (LinkedHashSet)
 *
 * This program demonstrates how LinkedHashSet maintains
 * insertion order while preventing duplicate bogies.
 *
 * @author Kishore
 * @version 5.0
 * -------------------------------------------------------
 */

import java.util.LinkedHashSet;

public class TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("   TRAIN CONSIST MANAGEMENT APP");
        System.out.println("======================================");

        // Create LinkedHashSet for train formation
        LinkedHashSet<String> trainFormation = new LinkedHashSet<>();

        // Add bogies
        trainFormation.add("Engine");
        trainFormation.add("Sleeper");
        trainFormation.add("Cargo");
        trainFormation.add("Guard");

        // Attempt to add duplicate
        trainFormation.add("Sleeper"); // duplicate

        // Display final formation
        System.out.println("\nTrain Formation (Insertion Order Maintained):");
        System.out.println(trainFormation);

        System.out.println("\nTotal Unique Bogies: " + trainFormation.size());

        System.out.println("--------------------------------------");
        System.out.println("Duplicates ignored, order preserved.");
    }
}