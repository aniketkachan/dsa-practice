package com.eburey.codepractice;

public class Provider {

    String providerId;
    String channel;
    int priority;
    boolean isActive;

    public Provider(String providerId, String channel, int priority, boolean isActive) {
        this.providerId = providerId;
        this.channel = channel;
        this.priority = priority;
    }

    public String getProviderId() {
        return providerId;
    }

    public void setProviderId(String providerId) {
        this.providerId = providerId;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }
}
