package com.selvaproject;

import org.testng.annotations.Test;

public class TestInvocation {
    // run the test multiple times
    // key word is - invocation
    @Test(priority = 2)
    public void add()
    {
        System.out.println("add me");
    }
    @Test(priority = 3)
    public void sub()
    {
        System.out.println("sub me");
    }
    @Test(priority = 4,invocationCount = 2)
    //here i mentioned invocation is 2 , so we get 2 times run
    public void multi()
    {
        System.out.println("multi me");
    }
    @Test(priority = 1)
    public void div()
    {
        System.out.println("div me");
    }
}
