package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class implictwait {
    public static void main(String[] args) throws NoSuchElementException {
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://github.com/login");
        driver.manage().window().maximize();
        driver.findElement(By.id("login_field")).sendKeys("thrinathreddyallu@gmail.com");
        driver.findElement(By.id("password")).sendKeys("Thrinath@2004");
        driver.findElement(By.xpath(".//input[@data-signin-label='Sign in']")).click();


    }
}