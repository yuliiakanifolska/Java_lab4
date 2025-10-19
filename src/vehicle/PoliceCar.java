package vehicle;

import human.Policeman;

public class PoliceCar extends Vehicle<Policeman> {

    public PoliceCar(int capacity) {
        super(capacity);
    }

    @Override
    public String toString() {
        return "PoliceCar (" + getOccupiedSeats() + "/" + getCapacity() + " поліцейських)";
    }
}
