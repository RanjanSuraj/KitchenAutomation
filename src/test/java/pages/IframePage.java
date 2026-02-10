package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class IframePage {

    WebDriver driver;
    WebDriverWait wait;

    public IframePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // iFrame section
    By iframeMenu = By.xpath("//h3[text()='iFrame']");

    // Play button (use contains for stability)
    By playButton = By.xpath("//button[contains(@aria-label,'Play')]");

    public void openIFrameSection() {
        driver.findElement(iframeMenu).click();
    }

    public By getPlayButton() {
        return playButton;
    }
}
