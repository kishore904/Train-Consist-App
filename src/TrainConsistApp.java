/**
 * -------------------------------------------------------
 * Train Consist Management App
 * Use Case 6: Map Bogie to Capacity (HashMap)
 *
 * This program demonstrates mapping of bogies to their
 * seating/load capacity using HashMap.
 *
 * @author Kishore
 * @version 6.0
 * -------------------------------------------------------
 */

import java.util.HashMap;
import java.util.Map;

public class TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("   TRAIN CONSIST MANAGEMENT APP");
        System.out.println("======================================");

        // Create HashMap for bogie-capacity mapping
        Map<String, Integer> bogieMap = new HashMap<>();

        // Add bogie capacity details
        bogieMap.put("Sleeper", 72);
        bogieMap.put("AC Chair", 60);
        bogieMap.put("First Class", 40);

        // Display bogie capacities
        System.out.println("\nBogie Capacity Mapping:");

        for (Map.Entry<String, Integer> entry : bogieMap.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }

        System.out.println("\nTotal Bogies: " + bogieMap.size());

        System.out.println("--------------------------------------");
        System.out.println("Mapping completed successfully.");
    }
}