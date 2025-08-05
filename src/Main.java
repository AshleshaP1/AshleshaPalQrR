import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Selenium\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            driver.get("https://maps.google.com");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            WebElement directionsBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[@aria-label='Directions']")));
            directionsBtn.click();

            WebElement startInput = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//input[@aria-label='Choose starting point, or click on the map...']")));
            startInput.sendKeys("Andheri West, Mumbai");
            startInput.sendKeys(Keys.ENTER);

            WebElement endInput = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//input[@aria-label='Choose destination, or click on the map...']")));
            endInput.sendKeys("91 Springboard, Vikhroli");
            endInput.sendKeys(Keys.ENTER);

            Thread.sleep(5000); 

            List<WebElement> steps = driver.findElements(
                    By.xpath("//div[@class='section-directions-trip-description']"));

            System.out.println("Driving Instructions:");
            for (WebElement step : steps) {
                System.out.println(step.getText());
            }

            TakesScreenshot screenshot = (TakesScreenshot) driver;
            File src = screenshot.getScreenshotAs(OutputType.FILE);
            File dest = new File("C:\\Selenium\\maps_screenshot.png");
            org.openqa.selenium.io.FileHandler.copy(src, dest);

            System.out.println("Screenshot saved successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
