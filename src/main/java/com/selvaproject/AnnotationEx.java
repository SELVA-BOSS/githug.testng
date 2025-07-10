package com.selvaproject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AnnotationEx {
    WebDriver driver;
    @BeforeMethod
    public void launch()
    {
      driver = new ChromeDriver();
        System.out.println("browser launch");
    }
    @Test
    public void google()
    {
        driver.get("https://www.google.com/");

        System.out.println("open google");
    }
    @AfterMethod
    public void close()
    {
        driver.manage().window().maximize();
        driver.close();
    }
}
