package parkinglot;

import parkingfloor.ParkingFloor;
import parkingspot.ParkingSpot;
import pricecalculation.HourlyPricingStrategy;
import pricecalculation.PricingStrategy;
import ticket.Ticket;
import vehicle.Vehicle;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class ParkingLot {
    private List<ParkingFloor> parkingFloors;
    private Map<String, Ticket> activeTickets;
    private PricingStrategy priceCalculation;

    public ParkingLot(List<ParkingFloor> parkingFloors) {
        this.parkingFloors = parkingFloors;
        this.activeTickets = new HashMap<>();
        this.priceCalculation = new HourlyPricingStrategy();
    }

    public Ticket parkVehicle(Vehicle incomingVehicle){
        for (ParkingFloor floor : parkingFloors){
            ParkingSpot availableSpot = floor.allocateParking(incomingVehicle);
            if(availableSpot!=null){
                   availableSpot.assignVehicle(incomingVehicle);
                   Ticket ticket  =  new Ticket(UUID.randomUUID().toString(), incomingVehicle,availableSpot, floor );
                   activeTickets.put(ticket.getTicketId(), ticket);
                   System.out.println("Vehicle parked at Floor " + floor.getFloorNumber() + ", Spot " + availableSpot.getSpotId());
                   return  ticket;
            }
        }
        throw new RuntimeException("Parking Lot is full");
    }
    public double unparkVehicle(String ticketId){
        Ticket ticket = activeTickets.remove(ticketId);
        if(ticket==null){
            throw new RuntimeException("Invalid Ticket");
        }
        double fare  = priceCalculation.calculate(ticket);
        ticket.getAllocatedSpot().releaseSpot();
        System.out.println("Vehicle is unparked : "+fare);
        return  fare;
    }
    public void showVacantSpot(){
        for (ParkingFloor floor : parkingFloors){
            System.out.println("Floor : "+floor.getFloorNumber());
            System.out.println(floor.getVacantSpotCountByType());
        }

    }
}
