package com.eburey.progressive.coding.practice.workerattendence;

import org.junit.jupiter.api.*;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.assertEquals;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestWorkerRegiserImpl {

    static WorkerRegisterImpl workerImpl;
    @BeforeAll
    static void setup(){
        workerImpl = new WorkerRegisterImpl();
    }

    @Order(1) @Test
    void testAdditionOfWorker(){
        assertEquals( true, workerImpl.addWorker("W1", "Developer", 100) );
    }

    @Order(2) @Test
    void testRegister(){
        assertEquals( "registered", workerImpl.register("W1", 10));
    }

    @Order(3) @Test
    void testGet(){
        assertEquals( "0", workerImpl.get("W1"));
    }

    @Order(4) @Test
    void test4Register(){
        assertEquals( "registered", workerImpl.register("W1", 30));
    }

    @Order(5) @Test
    void test5Get(){
        assertEquals( "20", workerImpl.get("W1"));
    }


}
