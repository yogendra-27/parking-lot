import parkingfloor.ParkingFloor;
import parkinglot.ParkingLot;
import parkingspot.ParkingSpot;
import ticket.Ticket;
import vehicle.Car;
import vehicle.Vehicle;
import vehicle.VehicleType;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<ParkingSpot> floor1Spots = new ArrayList<>();

        floor1Spots.add(new ParkingSpot(1, VehicleType.BIKE));
        floor1Spots.add(new ParkingSpot(2, VehicleType.CAR));
        floor1Spots.add(new ParkingSpot(3, VehicleType.BUS));
        floor1Spots.add(new ParkingSpot(4, VehicleType.CAR));

        ParkingFloor floor1 = new ParkingFloor(1, floor1Spots);

        List<ParkingFloor> floors = new ArrayList<>();
        floors.add(floor1);

        ParkingLot parkingLot = new ParkingLot(floors);

        Vehicle car = new Car("UP32-1234");

        parkingLot.showVacantSpot();

        Ticket ticket = parkingLot.parkVehicle(car);

        parkingLot.showVacantSpot();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        parkingLot.unparkVehicle(ticket.getTicketId());

        parkingLot.showVacantSpot();
    }
}