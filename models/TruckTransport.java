package models;

import java.util.List;

import interfaces.TransportStrategy;

public class TruckTransport implements TransportStrategy {

    private static final double PER_UNIT = 8.0;

    @Override
    public double calculateTransportCost(List<OrderLine> lines) {
        int totalUnits = lines.stream().mapToInt(OrderLine::getQuantity).sum();
        return totalUnits * PER_UNIT;
    }

    @Override
    public String getCarrierName() {
        return "Truck Transport (EUR 8/unit";
    }

}
