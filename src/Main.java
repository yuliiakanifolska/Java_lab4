import human.*;
import road.*;
import vehicle.Bus;
import vehicle.FireTruck;
import vehicle.PoliceCar;
import vehicle.Taxi;

public class Main {
    public static void main(String[] args) {
        // Створюємо транспорт
        Bus bus = new Bus(3);
        Taxi taxi = new Taxi(2);
        PoliceCar policeCar = new PoliceCar(2);
        FireTruck fireTruck = new FireTruck(1);

        bus.addPassenger(new Passenger("Anna"));
        bus.addPassenger(new Firefighter("Oleh"));
        bus.addPassenger(new Policeman("Mark"));

        taxi.addPassenger(new Passenger("Kate"));
        taxi.addPassenger(new Policeman("John"));

        policeCar.addPassenger(new Policeman("Max"));
        fireTruck.addPassenger(new Firefighter("Dmytro"));

        Road road = new Road();
        road.addVehicle(bus);
        road.addVehicle(taxi);
        road.addVehicle(policeCar);
        road.addVehicle(fireTruck);

        System.out.println("На дорозі всього людей: " + road.getTotalPeople());
        System.out.println("У автобусі пасажирів: " + bus.getOccupiedSeats());
        System.out.println("У таксі пасажирів: " + taxi.getOccupiedSeats());
        System.out.println("У поліцейській машині пасажирів: " + policeCar.getOccupiedSeats());
        System.out.println("У пожежній машині пасажирів: " + fireTruck.getOccupiedSeats());
    }
}
