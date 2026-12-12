
package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PumaWebsite {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();


        driver.get("https://in.puma.com/");


        driver.manage().window().maximize();


        System.out.println("Title: " + driver.getTitle());

    }
}

