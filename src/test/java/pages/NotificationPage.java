package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class NotificationPage {

    WebDriver driver;
    WebDriverWait wait;

    public NotificationPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    By notificationMenu = By.xpath("//h3[text()='Notification']");
    By triggerNotificationBtn = By.xpath("//button[@type='button']");

    // 1 second pause
    private void waitOneSecond() {
        try {
            Thread.sleep(1000); // 1 sec
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // Open Notification section
    public void openNotificationSection() {
        wait.until(ExpectedConditions.elementToBeClickable(notificationMenu)).click();
        waitOneSecond();
    }

    // Trigger notification and accept alert
    public void triggerNotificationAndAccept() {
        wait.until(ExpectedConditions.elementToBeClickable(triggerNotificationBtn)).click();
        waitOneSecond();

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();

        waitOneSecond();
    }
}
