/**
 * -------------------------------------------------------
 * Train Consist Management App
 * Use Case 2: Add Passenger Bogies (ArrayList Operations)
 *
 * This program demonstrates adding, removing, and checking
 * passenger bogies using ArrayList.
 *
 * @author Kishore
 * @version 2.0
 * -------------------------------------------------------
 */

import java.util.ArrayList;
import java.util.List;

public class TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("   TRAIN CONSIST MANAGEMENT APP");
        System.out.println("======================================");

        // Create ArrayList for passenger bogies
        List<String> passengerBogies = new ArrayList<>();

        // Add bogies
        passengerBogies.add("Sleeper");
        passengerBogies.add("AC Chair");
        passengerBogies.add("First Class");

        // Display bogies
        System.out.println("\nPassenger Bogies after addition:");
        System.out.println(passengerBogies);

        // Remove a bogie
        passengerBogies.remove("AC Chair");

        System.out.println("\nAfter removing AC Chair:");
        System.out.println(passengerBogies);

        // Check existence
        if (passengerBogies.contains("Sleeper")) {
            System.out.println("\n'Sleeper' bogie exists in the train.");
        } else {
            System.out.println("\n'Sleeper' bogie does NOT exist.");
        }

        // Final state
        System.out.println("\nFinal Train Consist:");
        System.out.println(passengerBogies);

        System.out.println("--------------------------------------");
        System.out.println("Operations completed successfully.");
    }
}