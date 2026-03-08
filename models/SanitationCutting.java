package models;

import java.util.List;

import interfaces.CuttingStrategy;

public class SanitationCutting implements CuttingStrategy {

    private static final double PER_UNIT = 20.0;
    private static final double MINIMUM = 100.0;

    @Override
    public double calculateCuttingCost(List<OrderLine> lines) {
        int totalUnits = lines.stream().mapToInt(OrderLine::getQuantity).sum();
        double cost = totalUnits * PER_UNIT;
        return Math.max(cost, MINIMUM);
    }

    @Override
    public String getMethodName() {
        return "Sanitation Cutting (EUR20/unit, min EUR 100)";
    }
}
