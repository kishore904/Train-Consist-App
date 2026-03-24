/**
 * -------------------------------------------------------
 * Train Consist Management App
 * Use Case 3: Track Unique Bogie IDs (HashSet)
 *
 * This program demonstrates how HashSet ensures that
 * duplicate bogie IDs are not allowed in the train.
 *
 * @author Kishore
 * @version 3.0
 * -------------------------------------------------------
 */

import java.util.HashSet;
import java.util.Set;

public class TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("   TRAIN CONSIST MANAGEMENT APP");
        System.out.println("======================================");

        // Create HashSet for bogie IDs
        Set<String> bogieIds = new HashSet<>();

        // Add bogie IDs (with duplicates intentionally)
        bogieIds.add("BG101");
        bogieIds.add("BG102");
        bogieIds.add("BG103");
        bogieIds.add("BG101"); // duplicate
        bogieIds.add("BG102"); // duplicate

        // Display unique bogie IDs
        System.out.println("\nBogie IDs after insertion (duplicates removed):");
        System.out.println(bogieIds);

        System.out.println("\nTotal unique bogies: " + bogieIds.size());

        System.out.println("--------------------------------------");
        System.out.println("Duplicate entries automatically ignored.");
    }
}