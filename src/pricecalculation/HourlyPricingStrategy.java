package pricecalculation;

import constant.Constant;
import ticket.Ticket;

import java.time.Duration;
import java.time.LocalDateTime;

public class HourlyPricingStrategy implements PricingStrategy {
    @Override
    public double calculate(Ticket ticket){
        long minutes  = Duration.between(ticket.getEntryTime(), LocalDateTime.now()).toMinutes();
        long hours = (long) Math.ceil(minutes/60.0);
        if(hours<1){
            hours =1;
        }
        double rate;

        switch (ticket.getParkedVehicle().getVehicleType()){
            case BIKE :
               rate =  Constant.BIKE_PER_HOUR;
               break;
            case CAR :
                rate = Constant.CAR_PER_HOUR;
                break;
            case BUS:
                rate = Constant.BUS_PER_HOUR;
                break;
            default: throw new IllegalStateException("Invalid Vehicle Type");
        }
        return hours*rate;
    }

}
