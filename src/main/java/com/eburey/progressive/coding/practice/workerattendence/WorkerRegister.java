package com.eburey.progressive.coding.practice.workerattendence;

public interface WorkerRegister {
    boolean addWorker(
            String workerId,
            String position,
            int compensation
    );

    String register(
            String workerId,
            int timestamp
    );

    String get(String workerId);
}
