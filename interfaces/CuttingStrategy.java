package interfaces;

import java.util.List;

import models.OrderLine;

public interface CuttingStrategy {

    double calculateCuttingCost(List<OrderLine> lines);

    String getMethodName();
}
