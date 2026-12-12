
package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PumaWebsite {

    public static void main(String[] args) {

        // Launch Chrome browser
        WebDriver driver = new ChromeDriver();

        // Open Puma website
        driver.get("https://in.puma.com/");

        // Maximize browser window
        driver.manage().window().maximize();

        // Print website title
        System.out.println("Title: " + driver.getTitle());

    }
}

