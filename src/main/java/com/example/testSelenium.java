package com.example;
//import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
// import org.openqa.selenium.OutputType;
// import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//import java.io.File;
//import java.lang.Thread;
// import org.testng.Assert;
// import dev.failsafe.internal.util.Assert;
//import org.openqa.selenium.devtools.idealized.Javascript;

public class testSelenium {

    public static void main(String[] args)
    {
        WebDriver driver = new ChromeDriver();

        //pause execution for 10 seconds
        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");

        //find locator using id
        WebElement textBoxById = driver.findElement(By.id("my-text-id"));
        String emailOne = "Testing 123";
        textBoxById.sendKeys(emailOne);

        //find locator using name attribute
        WebElement textBoxByAttribute = driver.findElement(By.name("my-text"));
        String emailTwo = "Testing 456";
        textBoxByAttribute.sendKeys(emailTwo);

        WebElement submitButton = driver.findElement(By.cssSelector("button"));

        //pause for 5 seconds
        //Thread.sleep(5000);
        //System.out.println("Thread sleep is called successfully");

        //highlight yellow
        JavascriptExecutor js = (JavascriptExecutor)driver;
        js.executeScript("arguments[0].setAttribute('style','border: solid 5px yellow');", submitButton);
        
        //submitButton.click();
        //driver.quit();

    }
}