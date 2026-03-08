package models;

import java.util.List;

import interfaces.TransportStrategy;

public class WaterTransport implements TransportStrategy {

    private static final double RATE = 0.05;
    private static final double MINIMUM = 150.0;

    @Override
    public double calculateTransportCost(List<OrderLine> lines) {
        double productTotal = lines.stream().mapToDouble(OrderLine::getLineTotal).sum();
        return Math.max(productTotal * RATE, MINIMUM);
    }

    @Override
    public String getCarrierName() {
        return "Water Transport (5% of order value, min EUR 150)";
    }
}
