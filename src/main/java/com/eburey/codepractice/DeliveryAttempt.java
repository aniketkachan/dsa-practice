package com.eburey.codepractice;

public class DeliveryAttempt {
    String notificationId;
    String providerId;
    boolean successful;
    long timestamp;

    public DeliveryAttempt(String notificationId, String providerId, boolean successful, long timestamp) {
        this.notificationId = notificationId;
        this.providerId = providerId;
        this.successful = successful;
        this.timestamp = timestamp;
    }

    public String getNotificationId() {
        return notificationId;
    }

    public void setNotificationId(String notificationId) {
        this.notificationId = notificationId;
    }

    public String getProviderId() {
        return providerId;
    }

    public void setProviderId(String providerId) {
        this.providerId = providerId;
    }

    public boolean isSuccessful() {
        return successful;
    }

    public void setSuccessful(boolean successful) {
        this.successful = successful;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}
