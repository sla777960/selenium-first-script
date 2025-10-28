package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

/**
 * Manual runner for quick ad-hoc checks (main/application variant).
 * 
 * This class is named FirstScriptMain to distinguish it from the test class.
 */
public class FirstScriptMain {
    /** Simple main entry point used for manual invocation. */
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://www.selenium.dev/selenium/web/web-form.html");
            driver.getTitle();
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
