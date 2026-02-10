package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CanvasPage {

    WebDriver driver;
    WebDriverWait wait;

    public CanvasPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    By canvasMenu = By.xpath("//h3[text()='Canvas']");
    By canvasArea = By.tagName("canvas"); // ONLY one canvas exists

    // Open Canvas section
    public void openCanvas() {
        wait.until(ExpectedConditions.elementToBeClickable(canvasMenu)).click();
    }

    // Scroll (needed to fully load canvas visuals)
    public void scrollDown() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,600)");
    }

    // ✅ Correct canvas click
    public void clickLetsEatProperly() {

        WebElement canvas = wait.until(
                ExpectedConditions.visibilityOfElementLocated(canvasArea)
        );

        Actions actions = new Actions(driver);

        /*
         These offsets are INSIDE the canvas
         Adjust slightly if needed (browser/zoom dependent)
        */
        int xOffset = 300;
        int yOffset = 200;

        actions
                .moveToElement(canvas, xOffset, yOffset).click().perform();

        // ⏸ Pause to SEE burger slide + text change
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
