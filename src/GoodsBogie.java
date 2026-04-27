public class GoodsBogie {

    private String shape;
    private String cargo;

    public GoodsBogie(String shape) {
        this.shape = shape;
    }

    public void assignCargo(String cargo) {
        try {
            if (shape.equals("Rectangular") && cargo.equals("Petroleum")) {
                throw new RuntimeException("Unsafe cargo!");
            }
            this.cargo = cargo;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            this.cargo = null;
        } finally {
            System.out.println("Assignment attempt completed.");
        }
    }

    public String getCargo() {
        return cargo;
    }
}