package models;

import interfaces.JobObserver;

public class SmsNotification implements JobObserver {

    private String phoneNumber;

    public SmsNotification(String phoneNumber) {
        this.phoneNumber = phoneNumber.trim();
    }

    @Override
    public void onJobUpdated(ProductionJob job) {
        System.out.printf(" [SMS -> %s] Job #%d status updated to %s. Total cost: EUR%.2f%n", phoneNumber,
                job.getJobId(), job.getStatus(), job.getTotalCost());
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

}
