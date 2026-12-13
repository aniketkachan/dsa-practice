package com.dsa.practice.sample.lfucache;

public class LFUCache {

    int capacity;
    int curSize;
    int curTime;
    Node[] cacheList;

    // Constructor to initialize values
    LFUCache(int capacity) {
        this.capacity = capacity;
        curSize = 0;
        curTime = 0;
        cacheList = new Node[capacity];
    }

    // Function to get the key's value
    int get(int key) {
        this.curTime++;
        if (this.capacity == 0){
            return  -1;
        }else {
            for(int i = 0; i< capacity; i++){
                if (this.cacheList[i] != null
                        && this.cacheList[i].key == key){
                    this.cacheList[i].cnt++;
                    this.cacheList[i].timeStamp = this.curTime;
                    return this.cacheList[i].value;
                }
            }
        }
        return -1;
    }

    void put (int key, int val){
        curTime ++;
        if (this.capacity == 0)
            return;

        for (int i = 0; i < this.capacity; i ++){
            if (this.cacheList[i] != null
                    && this.cacheList[i].key == key){
                this.cacheList[i].cnt++;
                this.cacheList[i].value = val;
                this.cacheList[i].timeStamp = curTime;
                return;
            }
        }

        if(curSize < this.capacity){
            curSize++;
            for (int i = 0 ; i < capacity; i++){
                if (this.cacheList[i] == null){
                    this.cacheList[i] = new Node( key, val, curTime);
                    return;
                }
            }
        }else{
            int minCnt = Integer.MAX_VALUE;
            int minTime = Integer.MAX_VALUE;
            int minIndex = -1;
            for (int i = 0; i < this.capacity; i ++){
                if ( this.cacheList[i] != null && (this.cacheList[i].cnt < minCnt
                || (this.cacheList[i].cnt == minCnt
                        && this.cacheList[i].timeStamp < minTime))){

                    minCnt = this.cacheList[i].cnt;
                    minTime = this.cacheList[i].timeStamp;
                    minIndex = i;
                }
            }
            this.cacheList[minIndex] = new Node(key, val, curTime);
        }



    }

}
