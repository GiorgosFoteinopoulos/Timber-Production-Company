package interfaces;

import java.util.List;

import models.OrderLine;

public interface TransportStrategy {

    double calculateTransportCost(List<OrderLine> lines);

    String getCarrierName();

}
