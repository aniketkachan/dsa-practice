package com.eburey.codepractice;

public class ScheduledTasks {
    public String notificationId;
    public long scheduledTime;

    public ScheduledTasks(String notificationId, long scheduledTime) {
        this.notificationId = notificationId;
        this.scheduledTime = scheduledTime;
    }

    public String getNotificationId() {
        return notificationId;
    }

    public void setNotificationId(String notificationId) {
        this.notificationId = notificationId;
    }

    public long getScheduledTime() {
        return scheduledTime;
    }

    public void setScheduledTime(long scheduledTime) {
        this.scheduledTime = scheduledTime;
    }
}
