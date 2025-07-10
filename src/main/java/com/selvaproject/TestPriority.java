package com.selvaproject;

import org.testng.annotations.Test;

public class TestPriority {
    //priority - set the order of execution
    //key word is - priority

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
