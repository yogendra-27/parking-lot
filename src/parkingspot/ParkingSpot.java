package parkingspot;


import vehicle.Vehicle;
import vehicle.VehicleType;

public class ParkingSpot {
    private final int spotId;
    private final VehicleType supportedVehicleType;
    private boolean occupied;
    private Vehicle occupyingVehicle;

    public ParkingSpot(int spotId, VehicleType supportedVehicleType) {
        this.spotId = spotId;
        this.supportedVehicleType = supportedVehicleType;
        this.occupied = false;
    }

    public synchronized boolean canAccommodate(Vehicle incomingVehicle) {
        return !occupied &&  incomingVehicle.getVehicleType() == supportedVehicleType;
    }

    public  synchronized void  assignVehicle(Vehicle incomingVehicle){
        this.occupyingVehicle = incomingVehicle;
        this.occupied = true;
    }
    public synchronized void releaseSpot() {
        this.occupyingVehicle = null;
        this.occupied = false;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public VehicleType getSupportedVehicleType() {
        return supportedVehicleType;
    }

    public int getSpotId() {
        return spotId;
    }

    public Vehicle getOccupyingVehicle() {
        return occupyingVehicle;
    }
}
