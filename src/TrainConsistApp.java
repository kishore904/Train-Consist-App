import java.util.ArrayList;
import java.util.List;

// Goods Bogie Class
class GoodsBogie {

    String type;
    String cargo;

    public GoodsBogie(String type, String cargo) {
        this.type = type;
        this.cargo = cargo;
    }

    public void display() {
        System.out.println(type + " → " + cargo);
    }
}

// Main Class
public class TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("   TRAIN CONSIST MANAGEMENT APP");
        System.out.println("======================================");

        // Create list of goods bogies
        List<GoodsBogie> bogies = new ArrayList<>();

        bogies.add(new GoodsBogie("Cylindrical", "Petroleum"));
        bogies.add(new GoodsBogie("Open", "Coal"));
        bogies.add(new GoodsBogie("Box", "Grain"));
        bogies.add(new GoodsBogie("Cylindrical", "Petroleum"));

        // Display bogies
        System.out.println("\nGoods Bogies:");
        for (GoodsBogie b : bogies) {
            b.display();
        }

        // Safety validation using Stream
        boolean isSafe = bogies.stream()
                .allMatch(b ->
                        !b.type.equals("Cylindrical") ||
                                b.cargo.equals("Petroleum")
                );

        // Display result
        if (isSafe) {
            System.out.println("\nTrain is SAFETY COMPLIANT ✅");
        } else {
            System.out.println("\nTrain is NOT SAFE ❌");
        }

        System.out.println("--------------------------------------");
        System.out.println("Safety validation completed.");
    }
}