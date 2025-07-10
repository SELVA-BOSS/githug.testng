package com.selvaproject;

import org.testng.annotations.Test;

public class ParaellelExample {
    @Test
    public void testMethod2() {
        System.out.println("TestClass2 - " + Thread.currentThread().getId());
    }
}
