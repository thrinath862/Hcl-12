
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class UdemyCourseTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(20));

        try {
            // 1. Open Udemy
            driver.get("https://www.udemy.com/");

            driver.manage().window().maximize();

            // 2. Search for Python course
            WebElement search = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector("input[placeholder*='Search']")));

            search.sendKeys("Python");
            search.sendKeys(Keys.ENTER);

            // 3. Wait for course results
            wait.until(ExpectedConditions.urlContains("courses"));

            List<WebElement> courses = wait.until(
                    ExpectedConditions.presenceOfAllElementsLocatedBy(
                            By.cssSelector("a[href*='/course/']")));

            System.out.println("Courses found: " + courses.size());

            // 4. Verify multiple course cards
            if (courses.size() > 1) {
                System.out.println("Multiple courses displayed");
            } else {
                System.out.println("Courses not displayed properly");
            }

            // 5. Apply rating filter
            WebElement ratingFilter = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//*[self::button or self::label]" +
                                    "[contains(.,'Ratings')]")));

            ratingFilter.click();

            WebElement ratingOption = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//*[contains(.,'4.5 & up')]")));

            ratingOption.click();

            // Wait for filtered results
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector("a[href*='/course/']")));

            // 6. Open first course
            List<WebElement> filteredCourses =
                    driver.findElements(
                            By.cssSelector("a[href*='/course/']"));

            WebElement firstCourse = filteredCourses.get(0);

            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].click();", firstCourse);

            // 7. Verify course details
            WebElement title = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.tagName("h1")));

            System.out.println("Course Title: " +
                    title.getText());

            WebElement rating = wait.until(
                    ExpectedConditions.presenceOfElementLocated(
                            By.cssSelector("[data-purpose*='rating']")));

            System.out.println("Course Rating: " +
                    rating.getText());

            List<WebElement> instructors =
                    driver.findElements(
                            By.cssSelector("a[href*='/user/']"));

            if (!instructors.isEmpty()) {
                System.out.println("Instructor: " +
                        instructors.get(0).getText());
            }

            System.out.println("Automation Completed!");

        } catch (Exception e) {
            System.out.println("Test Failed: " + e.getMessage());

        } finally {
            driver.quit();
        }
    }
}

