

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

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

        // Create bogie list
        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 56));
        bogies.add(new Bogie("First Class", 40));
        bogies.add(new Bogie("Luxury Coach", 80));

        System.out.println("\nAll Bogies:");
        for (Bogie b : bogies) {
            b.display();
        }

        // Apply Stream filter (capacity > 60)
        List<Bogie> filteredBogies = bogies.stream()
                .filter(b -> b.capacity > 60)
                .collect(Collectors.toList());

        System.out.println("\nFiltered Bogies (Capacity > 60):");
        for (Bogie b : filteredBogies) {
            b.display();
        }

        System.out.println("--------------------------------------");
        System.out.println("Stream filtering completed.");
    }
}