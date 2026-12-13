package com.wise.circuitbreaker.practice;

import java.time.Clock;
import java.time.Instant;

public class CircuitBreakerV3 {

    public enum State { OPEN, CLOSED, HALF_OPEN};

    public final int failureThresholdCnt;
    public final long retryTimeoutMillis;
    public Clock clock;

    public State currentStatus = State.CLOSED;
    public int failureCnt = 0;
    public Instant openStausStartTimeMillis;

    public static class CircuitBreakerV3Exception extends Exception {
        public CircuitBreakerV3Exception (String message){
            super(message);
        }
    }

    @FunctionalInterface
    public interface checkedSuplier<T>  {
        T get() throws Exception;
    }

    CircuitBreakerV3 (int failureThresholdCnt, long retryTimeoutMillis) throws  Exception{

        if (failureThresholdCnt < 0 || retryTimeoutMillis <= 0){
            throw new IllegalArgumentException("Invalid Request Parameter");
        }
        this.failureThresholdCnt = failureThresholdCnt;
        this.retryTimeoutMillis = retryTimeoutMillis;
        this.clock = Clock.systemUTC();
    }


    public <T> T execute (checkedSuplier<T> operation) throws Exception {

        evaluateStatus();

        if (currentStatus == State.OPEN){
            throw new CircuitBreakerV3Exception("Circuit Open, Request Rejected");
        }

        T result;
        try {
            result = operation.get();
            recordSuccess ();
            return result;
        }catch (Exception e){
            System.out.println("Caught exception "+e.getMessage());
            recordFailure();
            throw e;
        }

    }

    public void evaluateStatus() {

        if (currentStatus == State.OPEN && openStausStartTimeMillis != null) {

            if (clock.millis() - openStausStartTimeMillis.toEpochMilli()  >= retryTimeoutMillis){
                transitionTo (State.HALF_OPEN);
            }
        }
    }

    public void recordSuccess () {

        if (currentStatus == State.HALF_OPEN){
            transitionTo(State.CLOSED);
        }
    }

    public void recordFailure() {

        if ((currentStatus == State.CLOSED ) ){
            failureCnt ++;
            System.out.println("Failure Count "+ failureCnt);

            if (failureCnt >= failureThresholdCnt)
                transitionTo(State.OPEN);
        }else if (currentStatus == State.HALF_OPEN){
            transitionTo(State.OPEN);
        }
    }

    public void transitionTo (State newState){

        System.out.println(this.currentStatus+" --> "+newState);
        this.currentStatus = newState;
        if (newState == State.HALF_OPEN || newState == State.CLOSED){
            openStausStartTimeMillis = null;

            if (newState == State.CLOSED) failureCnt = 0;

        }
        if (newState == State.OPEN){
            openStausStartTimeMillis = Instant.now();

        }
    }

    public static void main(String[] args) throws Exception{

        CircuitBreakerV3 cb = new CircuitBreakerV3(3, 1000);
        String execute = cb.execute(() -> {
            return "Success Data";
        });
        System.out.println("Result "+ execute);

        for (int i = 0; i < 3; i++){
            try{
                cb.execute( () -> { throw new CircuitBreakerV3Exception("Issue with the provider"); });
            } catch (Exception e) {
                System.out.println(e.getMessage());
                //throw new RuntimeException(e);
            }
        }
        try{
            cb.execute( () -> { return "This won't work";});
        } catch (Exception e) {
            System.out.println(e.getMessage());
            //throw new RuntimeException(e);
        }


        Thread.sleep(1100);

        try{
            execute = cb.execute(() -> {
                return "It should be Open now.";
            });
            System.out.println("Result "+ execute);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            //throw new RuntimeException(e);
        }




    }


}

