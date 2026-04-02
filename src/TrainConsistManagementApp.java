class CargoSafetyException extends RuntimeException {
    CargoSafetyException(String msg) {
        super(msg);
    }
}

class GoodsBogie {
    String shape;

    GoodsBogie(String shape) {
        this.shape = shape;
    }

    void assignCargo(String cargo) {
        try {
            if (shape.equals("Rectangular") && cargo.equals("Petroleum")) {
                throw new CargoSafetyException("Unsafe cargo");
            }
            System.out.println("Cargo assigned");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Done");
        }
    }
}

public class TrainConsistManagementApp {
    public static void main(String[] args) {
        new GoodsBogie("Rectangular").assignCargo("Petroleum");
    }
}