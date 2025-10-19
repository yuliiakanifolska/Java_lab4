package vehicle;

import human.Human;

public class Taxi extends Vehicle<Human> {

    public Taxi(int capacity) {
        super(capacity);
    }

    @Override
    public String toString() {
        return "Taxi (" + getOccupiedSeats() + "/" + getCapacity() + " пасажирів)";
    }
}
