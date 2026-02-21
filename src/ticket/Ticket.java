package ticket;

import parkingfloor.ParkingFloor;
import parkingspot.ParkingSpot;
import vehicle.Vehicle;

import java.time.LocalDateTime;

public class Ticket {
    private String ticketId;
    private Vehicle parkedVehicle;
    private ParkingSpot allocatedSpot;
    private ParkingFloor allocatedFloor;
    private LocalDateTime entryTime;

    public Ticket(String ticketId, Vehicle parkedVehicle, ParkingSpot allocatedSpot, ParkingFloor allocatedFloor) {
        this.ticketId = ticketId;
        this.parkedVehicle = parkedVehicle;
        this.allocatedSpot = allocatedSpot;
        this.allocatedFloor = allocatedFloor;
        this.entryTime = LocalDateTime.now();
    }

    public String getTicketId() {
        return ticketId;
    }

    public Vehicle getParkedVehicle() {
        return parkedVehicle;
    }

    public ParkingSpot getAllocatedSpot() {
        return allocatedSpot;
    }

    public ParkingFloor getAllocatedFloor() {
        return allocatedFloor;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }
}
