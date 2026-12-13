package com.dsa.practice.sample.lfucache;

public class Node {
    int key, value;
    int timeStamp, cnt;

    Node(int key, int val, int timeStamp) {
        this.key = key;
        this.value = val;
        this.cnt = 1;
        this.timeStamp = timeStamp;
    }
}
