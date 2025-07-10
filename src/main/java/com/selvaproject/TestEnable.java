package com.selvaproject;

import org.testng.annotations.Test;

public class TestEnable {
    //set to false to skip the test
    //key word is - enabled
    // here i mentioned enabled false to skip this method
    @Test(enabled = false)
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
