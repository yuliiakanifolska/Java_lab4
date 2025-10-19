package vehicle;

import human.Firefighter;

public class FireTruck extends Vehicle<Firefighter> {

    public FireTruck(int capacity) {
        super(capacity);
    }

    @Override
    public String toString() {
        return "FireTruck (" + getOccupiedSeats() + "/" + getCapacity() + " пожежників)";
    }
}
