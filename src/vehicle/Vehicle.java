package vehicle;

import human.Human;
import java.util.ArrayList;
import java.util.List;

public abstract class Vehicle<T extends Human> {

    private final int capacity;
    private final List<T> passengers;

    protected Vehicle(int capacity) {
        this.capacity = capacity;
        this.passengers = new ArrayList<>();
    }

    public int getCapacity() {
        return capacity;
    }

    public int getOccupiedSeats() {
        return passengers.size();
    }

    public void addPassenger(T passenger) {
        if (passengers.size() >= capacity) {
            throw new IllegalStateException("Усі місця зайняті, неможливо посадити ще одного пасажира.");
        }
        passengers.add(passenger);
    }

    public void removePassenger(T passenger) {
        if (!passengers.remove(passenger)) {
            throw new IllegalArgumentException("Цього пасажира немає у транспорті.");
        }
    }

    public List<T> getPassengers() {
        return passengers;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " (місць: " + capacity + ", пасажирів: " + passengers.size() + ")";
    }
}
