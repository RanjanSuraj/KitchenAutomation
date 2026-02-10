package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SelectPage {

    WebDriver driver;
    WebDriverWait wait;

    public SelectPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    By selectMenu = By.xpath("//h3[text()='Select']");
    By singleSelectDropdown = By.xpath("//select[@id='spices-select-single']");
    By multiSelectDropdown = By.id("spices-select-multi");

    // Open Select section
    public void openSelectSection() {
        wait.until(ExpectedConditions.elementToBeClickable(selectMenu)).click();
    }

    // Single select → Ginger
    public void selectSingleDropdownValue() {
        WebElement singleDropdown =
                wait.until(ExpectedConditions.visibilityOfElementLocated(singleSelectDropdown));

        Select select = new Select(singleDropdown);
        select.selectByVisibleText("Ginger");
    }

    // Multi select → Garlic & Ginger
    public void selectMultipleDropdownValues() {
        WebElement multiDropdown =
                wait.until(ExpectedConditions.visibilityOfElementLocated(multiSelectDropdown));

        Select select = new Select(multiDropdown);

        select.selectByVisibleText("Garlic");
        select.selectByVisibleText("Ginger");
    }
}
