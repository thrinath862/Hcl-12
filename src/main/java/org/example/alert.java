
package org.example;

import org.openqa.selenium.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.edge.EdgeDriver;
import java.util.Scanner;

public class alert {

    public static void main(String args[]) throws Exception {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Select the appropriate number based on your choice");
        System.out.println("1. Simple Alert");
        System.out.println("2. Confirm Alert");
        System.out.println("3. Prompt Alert");
        System.out.println("Please select one number:");

        int select = scanner.nextInt();

        switch (select) {

            case 1:
                simplealert();
                break;

            case 2:
                confirmalert();
                break;

            case 3:
                promptalert();
                break;

            default:
                System.out.println("Invalid choice");
                break;
        }

        scanner.close();
    }

    private static void simplealert() {

        WebDriverManager.edgedriver().setup();

        WebDriver driver = new EdgeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.hyrtutorials.com/p/alertsdemo.html");

        driver.findElement(By.id("alertBox")).click();

        System.out.println(driver.switchTo().alert().getText());

        driver.switchTo().alert().accept();

        System.out.println(driver.findElement(By.id("output")).getText());

        driver.quit();
    }

    private static void confirmalert() throws Exception {

        WebDriverManager.edgedriver().setup();

        WebDriver driver = new EdgeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.hyrtutorials.com/p/alertsdemo.html");

        System.out.println(driver.findElement(By.id("output")).getText());

        Thread.sleep(2000);

        driver.findElement(By.id("confirmBox")).click();

        Thread.sleep(2000);

        System.out.println(driver.switchTo().alert().getText());

        Thread.sleep(2000);

        driver.switchTo().alert().accept();

        Thread.sleep(2000);

        System.out.println(driver.findElement(By.id("output")).getText());

        Thread.sleep(2000);

        driver.findElement(By.id("confirmBox")).click();

        Thread.sleep(2000);

        System.out.println(driver.switchTo().alert().getText());

        Thread.sleep(2000);

        driver.switchTo().alert().dismiss();

        Thread.sleep(2000);

        System.out.println(driver.findElement(By.id("output")).getText());

        driver.quit();
    }

    private static void promptalert() throws Exception {

        WebDriverManager.edgedriver().setup();

        WebDriver driver = new EdgeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.hyrtutorials.com/p/alertsdemo.html");

        System.out.println(driver.findElement(By.id("output")).getText());

        Thread.sleep(2000);

        driver.findElement(By.id("promptBox")).click();

        Thread.sleep(2000);

        System.out.println(driver.switchTo().alert().getText());

        Thread.sleep(2000);

        driver.switchTo().alert().sendKeys("Sabitha");

        driver.switchTo().alert().accept();

        Thread.sleep(2000);

        System.out.println(driver.findElement(By.id("output")).getText());

        driver.findElement(By.id("promptBox")).click();

        Thread.sleep(2000);

        System.out.println(driver.switchTo().alert().getText());

        driver.switchTo().alert().dismiss();

        Thread.sleep(2000);

        System.out.println(driver.findElement(By.id("output")).getText());

        driver.quit();
    }
}
