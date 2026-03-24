/**
 * -------------------------------------------------------
 * Train Consist Management App
 * Use Case 1: Initialize Train and Display Consist Summary
 *
 * This program initializes an empty train consist using
 * ArrayList and displays the initial bogie count.
 *
 * @author Kishore
 * @version 1.0
 * -------------------------------------------------------
 */

import java.util.ArrayList;
import java.util.List;

public class TrainConsistApp {

    public static void main(String[] args) {

        // Welcome message
        System.out.println("======================================");
        System.out.println("   TRAIN CONSIST MANAGEMENT APP");
        System.out.println("======================================");

        // Initialize train consist (empty list)
        List<String> trainConsist = new ArrayList<>();

        // Display initial state
        System.out.println("Train consist initialized successfully.");
        System.out.println("Initial bogie count: " + trainConsist.size());

        System.out.println("--------------------------------------");
        System.out.println("System ready to add bogies...");
    }
}