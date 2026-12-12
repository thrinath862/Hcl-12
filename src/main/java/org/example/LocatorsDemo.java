package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsDemo {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.facebook.com");

        // 1. ID Locator
        driver.findElement(By.id("_R_1h6kqtmappb6amH1_")).sendKeys("thrinath");

//        // 2. Name Locator
        driver.findElement(By.id("_R_1hmkqtmappb6amH1_")).sendKeys("12345");
//
//        // 3. ClassName Locator
//        driver.findElement(By.className("inputtext"));
//
//        // 4. TagName Locator
//        driver.findElement(By.tagName("input"));
//
//        // 5. LinkText Locator
//        driver.findElement(By.linkText("Forgotten password?"));
//
//        // 6. PartialLinkText Locator
//        driver.findElement(By.partialLinkText("Forgotten"));
//
//        // 7. CSS Selector
//        driver.findElement(By.cssSelector("#email"));
//
//        // 8. XPath
//        driver.findElement(By.xpath("//*[@id='email']"));
//
//        driver.quit();
    }
}
