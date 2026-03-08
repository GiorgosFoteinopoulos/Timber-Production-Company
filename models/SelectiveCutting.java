package models;

import interfaces.CuttingStrategy;
import java.util.List;

public class SelectiveCutting implements CuttingStrategy {
    private static final double RATE = 0.15;

    @Override
    public double calculateCuttingCost(List<OrderLine> lines) {
        double productTotal = lines.stream().mapToDouble(OrderLine::getLineTotal).sum();
        return productTotal * RATE;
    }

    @Override
    public String getMethodName() {
        return " Selective Cutting (15% of order value";
    }
}
