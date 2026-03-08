package models;

import java.util.List;

import interfaces.CuttingStrategy;

public class ClearCutting implements CuttingStrategy {

    private static final double FLAT_PER_LINE = 50.0;
    private static final double PER_UNIT = 5.0;

    @Override
    public double calculateCuttingCost(List<OrderLine> lines) {
        double cost = 0;
        for (OrderLine line : lines)
            cost += FLAT_PER_LINE + (line.getQuantity() * PER_UNIT);
        return cost;
    }

    @Override
    public String getMethodName() {
        return "Clear Cutting (EUR 50/line + EUR 5/unit";
    }
}
