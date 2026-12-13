package com.eburey.codepractice;
import java.util.*;
import java.util.stream.Collectors;

public class NotificationPlatformImpl implements NotificationPlatform {

    // Implement your data structures and methods here.
    HashSet<String> recipients;
    HashMap<String, Notification> notificationMap;;
    ArrayList<String> channels;
    ArrayList<String> statuses;
    PriorityQueue<ScheduledTasks> notificationScheduler;
    final int maxRetryCnt = 3;
    HashMap<String, Provider> providerHashMap;
    ArrayList<DeliveryAttempt> deliveryAttempts;

    public NotificationPlatformImpl(){
        recipients = new HashSet<>();
        notificationMap = new HashMap<>();
        channels = new ArrayList<>() ;
        channels.add("EMAIL");
        channels.add("SMS");
        channels.add("PUSH");

        statuses = new ArrayList<>();
        statuses.add("PENDING");
        statuses.add("SENT");
        statuses.add("DELIVERED");
        statuses.add("FAILED");

        notificationScheduler = new PriorityQueue<ScheduledTasks>(
                Comparator.comparingLong( (ScheduledTasks a) ->  a.scheduledTime )
                        .thenComparing( (ScheduledTasks a) -> a.notificationId ));

        providerHashMap = new HashMap<>();
        deliveryAttempts = new ArrayList<>();
    }

    @Override
    public boolean registerRecipient(String recipientId) {
        return recipients.add(recipientId);
    }

    @Override
    public boolean createNotification(
            String notificationId,
            String recipientId,
            String channel) {

        if (!recipients.contains(recipientId)){
            return false;
        }

        if (!channels.contains(channel)){
            return false;
        }

        if (notificationMap.containsKey(notificationId)){
            return false;
        }

        Notification notification = new Notification (notificationId, recipientId, channel, "PENDING");
        notificationMap.put(notificationId, notification);
        return true;
    }

    @Override
    public boolean updateStatus(
            String notificationId,
            String status) {
        Notification notification = notificationMap.get(notificationId);
        boolean isStatusUpdated = false;
        if (notification != null){
            String currentStatus = notification.getStatus();

            if (currentStatus.equals("PENDING") && status.equals("SENT")){
                notification.setStatus( status);
                isStatusUpdated = true;
            }

            if (currentStatus.equals("SENT") && ( status.equals("DELIVERED")  || status.equals("FAILED") ) ){
                notification.setStatus( status);
                isStatusUpdated = true;
            }
        }
        return isStatusUpdated;
    }

    @Override
    public String getStatus(String notificationId) {
        Notification notification = notificationMap.get(notificationId);
        if (notification != null){
            return notification.getStatus();
        }
        return "NOT_FOUND";
    }

    @Override
    public List<String> getNotificationsByRecipient(String recipientId) {

        List<String> list = notificationMap.values().stream().
                filter(n -> n.recipientId.equals(recipientId))
                .map(n -> n.notificationId).sorted().toList();

        if (list.isEmpty()){
            return List.of();
        }
        return list;
    }

    @Override
    public List<String> filterNotifications(String channel, String status) {
        if (!statuses.contains(status) || !channels.contains(channel) ){
            return List.of();
        }

        return notificationMap.values().stream()
                .filter(n -> (n.getChannel().equals(channel)
                        && n.getStatus().equals(status)))
                .map(n -> n.notificationId).sorted().toList();
    }

    @Override
    public List<String> getTopRecipients(int limit) {

        if (limit <= 0 ) {
            return List.of();
        }

        //// Count notifications for each recipient
        Map<String, Long> recipientMap =  notificationMap.values().stream()
                .collect( Collectors.groupingBy( n -> n.recipientId, Collectors.counting()) );

        // // Sort recipients by notification count (descending)
        //    // and recipient ID (ascending)
        return recipients.stream()
                .sorted( Comparator.<String>comparingLong( (n -> recipientMap.getOrDefault(n, 0l) ) )
                        .reversed()
                        .thenComparing(Comparator.naturalOrder())
                ).limit(limit).toList();

    }

    @Override
    public boolean scheduleNotification(String notificationId, long scheduledTime) {

        Notification notification = notificationMap.get(notificationId);
        //Notification must exist and have status PENDING.
        if (notification == null || scheduledTime < 0
                || !("PENDING".equals(notification.getStatus()))
                || notification.isScheduled() ){
            return false;
        }

        notification.setScheduled(true);
        notificationScheduler.add(new ScheduledTasks(notificationId, scheduledTime));
        return true;
    }

    @Override
    public List<String> processScheduledNotifications(long currentTime) {

        ArrayList<String> processedNotificationIds = new ArrayList<>();

        while ( !notificationScheduler.isEmpty()
        && notificationScheduler.peek().getScheduledTime() <= currentTime){

            ScheduledTasks task = notificationScheduler.peek();
            Notification notification = notificationMap.get(task.getNotificationId());
            if (notification != null
                && "PENDING".equals(notification.getStatus())){

                String notificationId = notification.getNotificationId();

                //Change successfully processed notifications from PENDING to SENT.
                updateStatus(notificationId, "SENT");
                notification.setScheduled(false);

                //Remove processed notifications from the active schedule.
                notificationScheduler.poll();
                processedNotificationIds.add(notificationId);
            } else if (notification != null
                    && !("PENDING".equals(notification.getStatus()))){
                //If a scheduled notification is no longer PENDING, discard its schedule without returning its ID.
                notificationScheduler.poll();
                notification.setScheduled(false);
            }else if (notification == null){
                notificationScheduler.poll();
            }
        }
        return processedNotificationIds;
    }

    @Override
    public boolean retryNotification(String notificationId, long retryTime) {

        boolean isRetried = false;

        Notification notification = notificationMap.get(notificationId);
        if (notification == null )
            return isRetried;

        String notificationStatus = notification.getStatus();
        int retryCnt = notification.getRetryCnt();
        ;
        //Only notifications with status FAILED are eligible.
        if ("FAILED".equals(notificationStatus)
                && retryCnt < maxRetryCnt     //Each notification may be retried a maximum of 3 times.
                && retryTime >= 0   //retryTime must be greater than or equal to 0.
                && !notification.isScheduled()){       //A notification cannot have more than one active retry schedule.


            //A successful retry request changes the notification status from FAILED to PENDING
            // and schedules it for retryTime.
            notification.setStatus("PENDING");
            if ( scheduleNotification(notificationId, retryTime) ){
                //Increment the retry count only when a retry is successfully scheduled.
                notification.setRetryCnt(retryCnt + 1);
                isRetried = true;
            }else {
                isRetried = false;
                notification.setStatus("FAILED");
            }
        }

        return isRetried;
    }

    @Override
    public int getRetryCount(String notificationId) {
        Notification notification = notificationMap.get(notificationId);
        if (notification != null){
            return notification.getRetryCnt();
        }
        return -1;
    }

    @Override
    public boolean registerProvider(String providerId, String channel, int priority) {


        if ( providerId ==null
                || providerId.isEmpty()   //providerId must be unique and nonempty.
                || providerHashMap.containsKey(providerId)  //providerId must be unique and nonempty.
                || !channels.contains(channel)  //channel must be EMAIL, SMS or PUSH
                || priority < 0     //priority must be greater than or equal to 0.
            ){
            return false;
        }else {

            Provider provider = new Provider(providerId, channel, priority, true );
            providerHashMap.put(providerId, provider);
            return true;
        }
    }

    @Override
    public String selectProvider(String channel) {

        List<Provider> list = providerHashMap.values().stream()
                .filter(p -> p.isActive && p.getChannel().equals(channel))
                .sorted(Comparator.comparingInt((Provider p) -> p.priority)
                        .thenComparing((Provider p) -> p.providerId))
                .limit(1).toList();
        if (list.isEmpty())
            return "NOT_FOUND";
        else
            return list.get(0).providerId;
    }

//    Remember that disabling an existing active provider should return true,
//    while disabling an unknown or already disabled provider should return false.
    @Override
    public boolean disableProvider(String providerId) {

        Optional<Provider> first = providerHashMap.values().stream()
                .filter(p -> p.providerId.equals(providerId) && p.isActive)
                .findFirst();
        if (first.isPresent()) {
            first.get().setActive(false);
            return true;
        }else {
            return false;
        }
    }

    /*
Rules:
- The notification must exist and currently have status SENT.
- The provider must exist, be active and support the notification's channel.
- timestamp must be nonnegative.
- A valid attempt must be recorded in the notification's delivery history.
- If successful is true, update status to DELIVERED.
- If successful is false, update status to FAILED.
- Return true only when the attempt is valid and recorded.
- Invalid attempts must not change the notification or its history.
Use the existing updateStatus() transitions for SENT → DELIVERED and SENT → FAILED.
     */
    @Override
    public boolean recordDeliveryAttempt(String notificationId, String providerId, boolean successful, long timestamp) {

        DeliveryAttempt deliveryAttempt;
        //The notification must exist and currently have status SENT.
        Optional<Notification> notification = Optional.ofNullable(notificationMap.get(notificationId));
        if ( !( notification.isPresent()
                && "SENT".equals(notification.get().getStatus()) ) ){
            return false;
        }
        //The provider must exist, be active and support the notification's channel.
        Notification notification1 = notification.get();
        String channel = notification1.getChannel();
        Optional<Provider> providerOptional = Optional.ofNullable(providerHashMap.get(providerId));
        if ( !( providerOptional.isPresent()
                && providerOptional.get().isActive
                && providerOptional.get().getChannel().equals(channel) ) ){
            return false;
        }
        if (timestamp < 0){
            return false;
        }
        boolean delivered = updateStatus(notificationId, (successful ? "DELIVERED" : "FAILED"));
        if (!delivered) {
            return false;
        }
        deliveryAttempt = new DeliveryAttempt(notificationId, providerOptional.get().getProviderId(), successful, timestamp);
        deliveryAttempts.add(deliveryAttempt);
        return true;
    }

    /*
    Return a list of delivery attempts in ascending timestamp order. For equal timestamps, preserve the order in which attempts were recorded.
    Each entry must have the format:
    timestamp|providerId|SUCCESS
    timestamp|providerId|FAILURE
     */
    @Override
    public List<String> getDeliveryHistory(String notificationId) {

        return deliveryAttempts.stream()
                .filter( d -> d.notificationId.equals(notificationId))
                .sorted(Comparator.comparingLong( d -> d.timestamp))
                .map( d -> d.timestamp+"|"+d.providerId+"|"+(d.successful ? "SUCCESS": "FAILURE")).toList();
    }
}

