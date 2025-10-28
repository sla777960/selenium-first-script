package test;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

/**
 * Converted to a JUnit test so Maven Surefire can execute it.
 * This test performs a simple interaction on the example web form:
 * - opens the page
 * - enters text
 * - clicks submit
 * - reads the resulting message
 */
public class FirstScript {
    @Test
    public void runScript() {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://www.selenium.dev/selenium/web/web-form.html");

            // Ensure short implicit wait for element lookups
            driver.manage().timeouts().implicitlyWait(Duration.ofMillis(500));

            WebElement textBox = driver.findElement(By.name("my-text"));
            WebElement submitButton = driver.findElement(By.cssSelector("button"));

            textBox.sendKeys("Selenium");
            submitButton.click();

            WebElement message = driver.findElement(By.id("message"));
            message.getText();
        } finally {
            driver.quit();
        }
    }
}