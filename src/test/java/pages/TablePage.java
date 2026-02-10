package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TablePage {

    WebDriver driver;
    WebDriverWait wait;

    public TablePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    By tableMenu = By.xpath("//h3[text()='Table']");
    By nameColumn = By.xpath("//button[@id='column-button-name']//child::span");
    By typeColumn = By.xpath("//button[@id='column-button-type']");
    By flavorColumn = By.xpath("//button[@id='column-button-flavor']");

    // 1 second pause method
    private void waitOneSecond() {
        try {
            Thread.sleep(1000); // 1 sec
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // Actions
    public void openTableSection() {
        wait.until(ExpectedConditions.elementToBeClickable(tableMenu)).click();
        waitOneSecond();
    }

    public void clickNameColumn() {
        wait.until(ExpectedConditions.elementToBeClickable(nameColumn)).click();
        waitOneSecond();
    }

    public void clickTypeColumn() {
        wait.until(ExpectedConditions.elementToBeClickable(typeColumn)).click();
        waitOneSecond();
    }

    public void clickFlavorColumn() {
        wait.until(ExpectedConditions.elementToBeClickable(flavorColumn)).click();
        waitOneSecond();
    }
}
