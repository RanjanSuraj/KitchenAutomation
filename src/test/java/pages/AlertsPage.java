package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AlertsPage {

    WebDriver driver;
    WebDriverWait wait;

    public AlertsPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    By alertMenu = By.xpath("//h3[text()='Alert']");
    By triggerAlert = By.xpath("//button[text()='Trigger an Alert']");
    By triggerConfirm = By.xpath("//button[text()='Trigger a Confirmation']");
    By triggerPrompt = By.xpath("//button[text()='Trigger a Prompt']");

    // ⏳ Hard wait method (ONLY for demo/learning)
    private void waitForDemo() {
        try {
            Thread.sleep(1000); // 30 seconds
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // Click Alert section
    public void openAlertSection() {
        wait.until(ExpectedConditions.elementToBeClickable(alertMenu)).click();
        waitForDemo();
    }

    // 1️⃣ Simple Alert
    public void handleSimpleAlert() {
        wait.until(ExpectedConditions.elementToBeClickable(triggerAlert)).click();

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        waitForDemo();   // see alert
        alert.accept();

        waitForDemo();   // after accepting
    }

    // 2️⃣ Confirmation Alert
    public void handleConfirmationAlert() {
        wait.until(ExpectedConditions.elementToBeClickable(triggerConfirm)).click();

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        waitForDemo();
        alert.accept();

        waitForDemo();
    }

    // 3️⃣ Prompt Alert
    public void handlePromptAlert() {
        wait.until(ExpectedConditions.elementToBeClickable(triggerPrompt)).click();

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        waitForDemo();
        alert.sendKeys("hello Kitchen");

        waitForDemo();
        alert.accept();

        waitForDemo();
    }
}
