package vehicle;

import human.Human;

public class Bus extends Vehicle<Human> {

    public Bus(int capacity) {
        super(capacity);
    }

    @Override
    public String toString() {
        return "Bus (" + getOccupiedSeats() + "/" + getCapacity() + " пасажирів)";
    }
}
