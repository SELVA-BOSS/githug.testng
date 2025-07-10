package com.selvaproject;

import org.testng.annotations.Test;

public class ParallelMethods {
    @Test
    public void method1()
    {
        System.out.println("Method1 - " + Thread.currentThread().getId());
    }
//parallel method execution
    @Test
    public void method2()
    {
        System.out.println("Method2 - " + Thread.currentThread().getId());
    }
}
