package com.eburey.progressive.coding.practice.workerattendence;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class Test2WorkerRegiserImpl {

    static WorkerRegisterImpl workerImpl;
    @BeforeAll
    static void setup(){
        workerImpl = new WorkerRegisterImpl();
    }

    @Order(1) @Test
    void testAdditionOfWorker(){
        assertEquals( true, workerImpl.addWorker("W2", "Manager", 150) );
    }

    @Order(2) @Test
    void test2Register(){
        assertEquals( "registered", workerImpl.register("W2", 40));
    }

    @Order(3) @Test
    void test3Register(){
        assertEquals( "registered", workerImpl.register("W2", 60));
    }

    @Order(4) @Test
    void test4Register(){
        assertEquals( "registered", workerImpl.register("W2", 80));
    }

    @Order(5) @Test
    void test5Get(){
        assertEquals( "20", workerImpl.get("W2"));
    }

    @Order(6) @Test
    void test6Register(){
        assertEquals( "registered", workerImpl.register("W2", 110));
    }

    @Order(7) @Test
    void test7Get(){
        assertEquals( "50", workerImpl.get("W2"));
    }


}
