package com.eburey.progressive.coding.practice.workerattendence;

import java.util.HashMap;

public class WorkerRegisterImpl implements WorkerRegister{

    HashMap<String, Worker> workerMap;

    public WorkerRegisterImpl() {
        this.workerMap = new HashMap<>();
    }

    @Override
    public boolean addWorker(String workerId, String position, int compensation) {
        boolean result = false;

        if (workerId != null
                && workerId.isEmpty()
                && position != null
                && position.isEmpty()
                && compensation < 0){
            return false;
        }

        Worker worker = workerMap.get(workerId);
        if (worker == null ){
            worker = new Worker(workerId,position, compensation);
            workerMap.put(workerId, worker);
            result = true;
        }
        return result;
    }

    @Override
    public String register(String workerId, int timestamp) {

        String result = "invalid_request";
        Worker worker = workerMap.get(workerId);
        if (worker == null){
            return result;
        }
        Integer timestamp1 = worker.getTimestamp();
        Integer totalTime = worker.getTotalTime();
        if (timestamp1 == null
                && totalTime == null){  //not in office , entry time
            worker.setTimestamp(timestamp);
            result = "registered";
        } else if (timestamp1 != null
                    && totalTime == null){  //inside the office, exit time
            totalTime = timestamp - timestamp1;
            worker.setTotalTime(totalTime);
            worker.setTimestamp(null);
            result = "registered";
        } else if (totalTime != null
                    && timestamp1 == null){ //again inside the office.
            worker.setTimestamp(timestamp);
            result = "registered";
        } else if (totalTime != null
                && timestamp1 != null){ //exit time.

            totalTime = totalTime + ( timestamp - timestamp1);
            worker.setTotalTime(totalTime);
            worker.setTimestamp(null);
            result = "registered";
        }
        return result;
    }

    @Override
    public String get(String workerId) {
        String result = "";
        Worker worker = workerMap.get(workerId);
        if (worker != null){
            Integer timestamp = worker.getTimestamp();
            Integer totalTime = worker.getTotalTime();

            if ( totalTime ==null){
                return  String.valueOf("0");
            } else if (totalTime != null){
                return String.valueOf(totalTime);
            }
        }
        return result;
    }
}
