import java.util.*;
import java.util.stream.Collectors;

// ---------------- Bogie Class ----------------
class Bogie {
    String name;
    int capacity;

    public Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public String toString() {
        return name + " -> Capacity: " + capacity;
    }
}

// ---------------- Main Class ----------------
public class TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("===== TRAIN CONSIST MANAGEMENT APP (UC9) =====");

        List<Bogie> bogies = new ArrayList<>();

        // Add bogies (duplicates for grouping demo)
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 56));
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("First Class", 24));
        bogies.add(new Bogie("AC Chair", 56));

        // 🔹 Grouping
        Map<String, List<Bogie>> grouped =
                bogies.stream()
                        .collect(Collectors.groupingBy(Bogie::getName));

        // 🔹 Print grouped result
        System.out.println("\nGrouped Bogies:");

        for (String key : grouped.keySet()) {
            System.out.println("\n" + key + ":");
            for (Bogie b : grouped.get(key)) {
                System.out.println("  " + b);
            }
        }
    }
}