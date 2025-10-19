package vehicle;

import human.*;
import road.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class VehicleTest {

    @Test
    public void testBusCanAddDifferentHumans() {
        Bus bus = new Bus(3);

        bus.addPassenger(new Passenger("Anna"));
        bus.addPassenger(new Firefighter("Oleh"));
        bus.addPassenger(new Policeman("Mark"));

        assertEquals(3, bus.getOccupiedSeats(),
                "У автобусі має бути 3 пасажири");

        assertThrows(IllegalStateException.class, () -> {
            bus.addPassenger(new Passenger("Katie"));
        });
    }

    @Test
    public void testPoliceCarAllowsOnlyPolicemen() {
        PoliceCar policeCar = new PoliceCar(2);

        policeCar.addPassenger(new Policeman("John"));
        policeCar.addPassenger(new Policeman("Alex"));

        assertEquals(2, policeCar.getOccupiedSeats());

    }

    @Test
    public void testFireTruckCapacityLimit() {
        FireTruck fireTruck = new FireTruck(1);
        fireTruck.addPassenger(new Firefighter("Oleh"));

        assertThrows(IllegalStateException.class, () -> {
            fireTruck.addPassenger(new Firefighter("Ivan"));
        });
    }

    @Test
    public void testRemovePassenger() {
        Bus bus = new Bus(2);
        Passenger p1 = new Passenger("Anna");
        Passenger p2 = new Passenger("Bob");

        bus.addPassenger(p1);
        bus.addPassenger(p2);

        bus.removePassenger(p1);
        assertEquals(1, bus.getOccupiedSeats());

        assertThrows(IllegalArgumentException.class, () -> {
            bus.removePassenger(p1); // вже видалений
        });
    }

    @Test
    public void testRoadTotalPeopleCount() {
        Bus bus = new Bus(3);
        bus.addPassenger(new Passenger("Anna"));
        bus.addPassenger(new Firefighter("Oleh"));

        PoliceCar car = new PoliceCar(2);
        car.addPassenger(new Policeman("Mark"));

        Road road = new Road();
        road.addVehicle(bus);
        road.addVehicle(car);

        assertEquals(3, road.getTotalPeople(),
                "На дорозі має бути 3 людини");
    }

    @Test
    public void testBusCanAddAfterRemoval() {
        Bus bus = new Bus(2);
        Passenger anna = new Passenger("Anna");
        Passenger bob = new Passenger("Bob");

        bus.addPassenger(anna);
        bus.addPassenger(bob);

        bus.removePassenger(anna);
        bus.addPassenger(new Firefighter("Oleh"));

        assertEquals(2, bus.getOccupiedSeats(),
                "Після видалення пасажира має бути знову 2 зайнятих місця");
    }

    @Test
    public void testEmptyRoad() {
        Road road = new Road();
        assertEquals(0, road.getTotalPeople(),
                "Порожня дорога не повинна мати пасажирів");
    }


}

