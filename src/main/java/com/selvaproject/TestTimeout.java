package com.selvaproject;

import org.testng.annotations.Test;

public class TestTimeout {
    //max time a test method is allowed to run
    @Test(priority = 2)
    public void add()
    {
        System.out.println("add me");
    }
    {
        System.out.println("sub me");
    }
    @Test(priority = 4)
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
