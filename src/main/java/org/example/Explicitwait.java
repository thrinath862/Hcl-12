package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Explicitwait {
    public static void main(String[] args) throws NoSuchElementException {
        WebDriver driver=new ChromeDriver();
        driver.get("https://github.com/login");
        driver.manage().window().maximize();
        driver.findElement(By.id("login_field")).sendKeys("thrinathreddyallu@gmail.com");
        driver.findElement(By.id("password")).sendKeys("Thrinath@2004");
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(".//input[@data-signin-label='Sign']"))).click();


    }
}