package com.wise.circuitbreaker.practice;

import java.time.Instant;

public class CircuitBreakerPractice {

    //States - ClOSED, OPEN, HALF_OPEN

    public enum State {
        CLOSED, OPEN, HALF_OPEN
    }
    private final int failureThreshold;
    private final long retryTimeOutMillis;

    private State currentState = State.CLOSED;
    private Instant openStateStartTime;
    private int failureCnt = 0;

    public CircuitBreakerPractice(int failureThreshold, long retryTimeOutMillis) {
        this.failureThreshold = failureThreshold;
        this.retryTimeOutMillis = retryTimeOutMillis;
    }

    //Function Interface that allow operation which can throw checked exception
    @FunctionalInterface
    public interface CheckedSupplier<T> {
        T get () throws Exception;
    }

    //define exception class to throw runtime exception
    //Custom runtime exception thrown when CircuitBreaker rejects the traffic
    public static class CircuitBreakerPracticeException extends  RuntimeException{
        public CircuitBreakerPracticeException(String message) {
            super(message);
        }
    }

    //Define execute method which will execute the operation
    public <T> T execute(CheckedSupplier<T> operation) throws Exception{

        evaluateStateTransition ();

        if (this.currentState == State.OPEN){
            throw new CircuitBreakerPracticeException("Circuit is OPEN. Request Rejected.");
        }
        try {
            T result = operation.get();
            recordSuccess();
            return result;
        } catch (Exception e) {
            //update retry timeout
            recordFailure();
            throw e;
        }

    }

    private void recordFailure (){
        if  ( this.currentState == State.CLOSED ){
            this.failureCnt ++;
            System.out.println("Failure count: " + failureCnt );
            if (failureCnt >= failureThreshold){
                transitionTo(State.OPEN);
            }
        }else if (this.currentState == State.HALF_OPEN){
            transitionTo(State.OPEN);
        }
    }

    //if success then close the half open state.
    private void recordSuccess (){
        if (this.currentState == State.HALF_OPEN){
            transitionTo(State.CLOSED);
        }
    }
    private void evaluateStateTransition (){
        if (currentState == State.OPEN && openStateStartTime != null){

            long elapsed = Instant.now().toEpochMilli() - openStateStartTime.toEpochMilli();
            if (elapsed >= retryTimeOutMillis){
                transitionTo (State.HALF_OPEN);
            }
        }
    }

    private void transitionTo (State newState){
        System.out.println(" [CircuitBreaker] "+this.currentState+" --> "+newState);

        this.currentState = newState;

        if (newState == State.HALF_OPEN || newState == State.CLOSED){
            this.openStateStartTime = null;
            if (newState == State.CLOSED){
                this.failureCnt = 0;
            }
        } else if (newState == State.OPEN){
            this.openStateStartTime = Instant.now();
        }
    }

    public static void main(String[] args) {

        //by default state will be closed
        // if got failure then change state to open
        //
        CircuitBreakerPractice circuitBreakerPractice = new CircuitBreakerPractice(2, 1000);

        //1. Success call
        try {
            String result = circuitBreakerPractice.execute(() -> "Success Data");
            System.out.println("Result: "+result);
        } catch (Exception e) {
            System.out.println("Caught: "+ e.getMessage());
        }

        //2. trigger 2 failure to force the break to trip Open
        for (int i = 0; i< 2; i++){
            try {
                String result = circuitBreakerPractice.execute(() ->  { throw new RuntimeException("Service Error");});
                System.out.println("Result: "+result);
            } catch (Exception e) {
                System.out.println("Execution failed as expected: "+ e.getMessage());
            }
        }

        //3. Try to access now, it won't run as circuit is open
        try {
            String result = circuitBreakerPractice.execute(() -> "Won't run");
            System.out.println("Result: "+result);
        } catch (Exception e) {
            System.out.println("Caught: "+ e.getMessage());
        }


    }
}
