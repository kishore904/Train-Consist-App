import java.util.*;

public class TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println(" TRAIN CONSIST MANAGEMENT APP ");
        System.out.println("=================================");

        List<PassengerBogie> bogies = new ArrayList<>();

        // 🔹 Add bogies
        bogies.add(new PassengerBogie("Sleeper", 72));
        bogies.add(new PassengerBogie("AC Chair", 56));
        bogies.add(new PassengerBogie("First Class", 24));

        // 🔹 Before Sorting
        System.out.println("\nBefore Sorting:");
        for (PassengerBogie b : bogies) {
            System.out.println(b);
        }

        // 🔹 Sorting (UC7)
        bogies.sort(Comparator.comparingInt(PassengerBogie::getCapacity));

        // 🔹 After Sorting
        System.out.println("\nAfter Sorting (By Capacity):");
        for (PassengerBogie b : bogies) {
            System.out.println(b);
        }

        // 🔥 UC8: Filter using Streams
        System.out.println("\nFiltered Bogies (Capacity > 60):");

        List<PassengerBogie> filtered = bogies.stream()
                .filter(b -> b.getCapacity() > 60)   // ✅ FIXED lambda
                .toList();

        for (PassengerBogie b : filtered) {
            System.out.println(b);
        }
    }
}