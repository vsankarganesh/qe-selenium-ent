package pages;

import java.time.Duration;

import config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;

        int timeout = Integer.parseInt(
            ConfigReader.getInstance().getProperty("explicit.wait")
        );

        this.wait = new WebDriverWait(
            driver, Duration.ofSeconds(timeout)
        );
    }

    protected void click(By locator) {
        wait.until(
            ExpectedConditions.elementToBeClickable(locator)
        ).click();
    }

    protected void type(By locator, String text) {
        wait.until(
            ExpectedConditions.visibilityOfElementLocated(locator)
        ).sendKeys(text);
    }

    protected String getText(By locator) {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(locator)
        ).getText();
    }
}