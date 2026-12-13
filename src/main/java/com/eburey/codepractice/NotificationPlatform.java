package com.eburey.codepractice;

import java.util.List;

public interface NotificationPlatform {

    boolean registerRecipient(String recipientId);

    boolean createNotification(
            String notificationId,
            String recipientId,
            String channel
    );

    boolean updateStatus(
            String notificationId,
            String status
    );

    String getStatus(String notificationId);

    List<String> getNotificationsByRecipient(
            String recipientId
    );


    List<String> filterNotifications(
            String channel,
            String status
    );


    List<String> getTopRecipients(int limit);


    boolean scheduleNotification(
            String notificationId,
            long scheduledTime
    );


    List<String> processScheduledNotifications(
            long currentTime
    );

    boolean retryNotification(
            String notificationId,
            long retryTime
    );
    int getRetryCount(String notificationId);

    boolean registerProvider(String providerId, String channel, int priority);

    String selectProvider(String channel);

    boolean disableProvider(String providerId);

    boolean recordDeliveryAttempt(
            String notificationId,
            String providerId,
            boolean successful,
            long timestamp
    );

    List<String> getDeliveryHistory(String notificationId);

}
