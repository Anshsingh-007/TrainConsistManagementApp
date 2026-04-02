class InvalidCapacityException extends Exception {
    InvalidCapacityException(String msg) {
        super(msg);
    }
}

class PassengerBogie {
    int capacity;

    PassengerBogie(int capacity) throws InvalidCapacityException {
        if (capacity <= 0) {
            throw new InvalidCapacityException("Invalid capacity");
        }
        this.capacity = capacity;
    }
}

public class TrainConsistManagementApp {
    public static void main(String[] args) {
        try {
            new PassengerBogie(0);
        } catch (InvalidCapacityException e) {
            System.out.println(e.getMessage());
        }
    }
}