package com.selvaproject;

import org.testng.annotations.Test;

public class TestGroups
{
    //used to categorize test methods
    //we can run a specific sets of test
    //create a .xml file and paste file and include and exclude test
    @Test(groups = {"smoke"})
            public void testLogin()
    {
        System.out.println("smoke login test");

    }
    @Test(groups = {"regression"})
    public void testSearch()
    {
        System.out.println("Regression test search");
    }
    @Test(groups = {"sanity"})
    public void testCheckout()
    {
        System.out.println("Regression + Sanity : Checkout test");
    }
}
