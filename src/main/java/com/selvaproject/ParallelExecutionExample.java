package com.selvaproject;

import org.testng.annotations.Test;

public class ParallelExecutionExample {
    @Test
    public void testMethod1()
    {
        System.out.println("TestClass1 - " + Thread.currentThread().getId());
    }
}

