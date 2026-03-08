package interfaces;

import models.ProductionJob;

public interface JobObserver {

    void onJobUpdated(ProductionJob job);
}
