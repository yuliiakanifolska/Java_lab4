package road;

import vehicle.Vehicle;
import human.Human;
import java.util.ArrayList;
import java.util.List;

public class Road {

    private final List<Vehicle<?>> vehiclesOnRoad = new ArrayList<>();

    public void addVehicle(Vehicle<?> vehicle) {
        vehiclesOnRoad.add(vehicle);
    }

    public List<Vehicle<?>> getVehicles() {
        return vehiclesOnRoad;
    }

    public int getTotalPeople() {
        int total = 0;
        for (Vehicle<?> vehicle : vehiclesOnRoad) {
            total += vehicle.getPassengers().size();
        }
        return total;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Road:\n");
        for (Vehicle<?> vehicle : vehiclesOnRoad) {
            sb.append(" - ").append(vehicle).append("\n");
        }
        sb.append("Загальна кількість людей: ").append(getTotalPeople());
        return sb.toString();
    }
}
