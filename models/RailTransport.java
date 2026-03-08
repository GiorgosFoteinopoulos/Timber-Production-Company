package models;

import java.util.List;

import interfaces.TransportStrategy;

public class RailTransport implements TransportStrategy {

    private static final double FLAT_FEE = 200.0;
    private static final double PER_UNIT = 3.0;

    @Override
    public double calculateTransportCost(List<OrderLine> lines) {
        int totalUnits = lines.stream().mapToInt(OrderLine::getQuantity).sum();
        return FLAT_FEE + (totalUnits * PER_UNIT);
    }

    @Override
    public String getCarrierName() {
        return " Rail Transport (EUR 200 flat + EUR 3/unit";
    }

}
