package com.eburey.progressive.coding.practice.workerattendence;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class Test3WorkerRegiserImpl {

    static WorkerRegisterImpl workerImpl;
    @BeforeAll
    static void setup(){
        workerImpl = new WorkerRegisterImpl();
    }

    @Order(1) @Test
    void testAdditionOfWorker(){
        assertEquals( true, workerImpl.addWorker("W3", "Developer", 100) );
    }

    @Order(2) @Test
    void test2AdditionOfWorker(){
        assertEquals( false, workerImpl.addWorker("W3", "Manager", 200) );
    }

    @Order(3) @Test
    void test3Register(){
        assertEquals( "invalid_request", workerImpl.register("UNKNOWN", 120));
    }

   @Order(7) @Test
    void test7Get(){
        assertEquals( "", workerImpl.get("UNKNOWN"));
    }


}
