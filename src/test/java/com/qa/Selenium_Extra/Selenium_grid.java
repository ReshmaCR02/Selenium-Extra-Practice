package com.qa.Selenium_Extra;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class Selenium_grid {
	
	@Test(priority = 0)
    public static void chromeBrowser() throws MalformedURLException, InterruptedException {

    	//Google Chrome
        ChromeOptions options = new ChromeOptions();
        WebDriver driver = new RemoteWebDriver(new URL("http://localhost:4444"),options);
        driver.get("https://www.saucedemo.com/");
        
        WebElement uname = driver.findElement(By.id("user-name"));
        uname.sendKeys("standard_user");
        
        WebElement passw = driver.findElement(By.id("password"));
        passw.sendKeys("secret_sauce");
        
        WebElement lbutton = driver.findElement(By.id("login-button"));
        lbutton.click();
        
        Thread.sleep(40000);
        driver.quit();
    }
    
	@Test(priority = 1)
    public static void firefoxBrowser() throws MalformedURLException, InterruptedException {
        //Firefox
        FirefoxOptions options1 = new FirefoxOptions();
        WebDriver driver1 = new RemoteWebDriver(new URL("http://localhost:4444"),options1);
        driver1.get("https://www.saucedemo.com/");
        
        WebElement uname1 = driver1.findElement(By.id("user-name"));
        uname1.sendKeys("standard_user");
        
        WebElement passw1 = driver1.findElement(By.id("password"));
        passw1.sendKeys("secret_sauce");
        
        WebElement lbutton1 = driver1.findElement(By.id("login-button"));
        lbutton1.click();
        
        Thread.sleep(60000);
        driver1.quit();
            
    }
}