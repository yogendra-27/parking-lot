package parkingfloor;

import parkingspot.ParkingSpot;
import vehicle.Vehicle;
import vehicle.VehicleType;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ParkingFloor {
    private  int floorNumber;
    private List<ParkingSpot> parkingSpots;

    public ParkingFloor(int floorNumber, List<ParkingSpot> parkingSpots) {
        this.floorNumber = floorNumber;
        this.parkingSpots = parkingSpots;
    }
    public ParkingSpot allocateParking(Vehicle incomingVehicle){
        return  parkingSpots.stream().filter(spot -> spot.canAccommodate(incomingVehicle)).findFirst().get();
    }

    public Map<VehicleType, Long> getVacantSpotCountByType(){
        return parkingSpots.stream().filter(spot -> !spot.isOccupied()).collect(Collectors.groupingBy(ParkingSpot::getSupportedVehicleType,Collectors.counting()));
    }

    public long getAvailableSpotCount(VehicleType type) {
        return parkingSpots.stream()
                .filter(spot -> !spot.isOccupied())
                .filter(spot -> spot.getSupportedVehicleType() == type)
                .count();
    }
    public int getFloorNumber(){
        return floorNumber;
    }

}
