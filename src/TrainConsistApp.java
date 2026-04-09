/**
 * -------------------------------------------------------
 * Train Consist Management App
 * Use Case 7: Sort Bogies by Capacity (Comparator)
 *
 * This program demonstrates sorting of bogie objects
 * based on seating capacity using Comparator.
 *
 * @author Kishore
 * @version 7.0
 * -------------------------------------------------------
 */

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// -------------------------------------------------------
// Bogie Class
// -------------------------------------------------------
class Bogie {

    String name;
    int capacity;

    public Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    public void display() {
        System.out.println(name + " → Capacity: " + capacity);
    }
}

// -------------------------------------------------------
// Main Class
// -------------------------------------------------------
public class TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("   TRAIN CONSIST MANAGEMENT APP");
        System.out.println("======================================");

        // Create list of bogies
        List<Bogie> bogies = new ArrayList<>();

        // Add bogies
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 56));
        bogies.add(new Bogie("First Class", 40));

        System.out.println("\nBefore Sorting:");
        for (Bogie b : bogies) {
            b.display();
        }

        // Sort using Comparator (ascending order)
        bogies.sort(Comparator.comparingInt(b -> b.capacity));

        System.out.println("\nAfter Sorting (By Capacity):");
        for (Bogie b : bogies) {
            b.display();
        }

        System.out.println("--------------------------------------");
        System.out.println("Sorting completed successfully.");
    }
}