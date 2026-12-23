package base;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import config.ConfigReader;
import drivers.DriverFactory;
import utils.ScreenshotUtils;

public abstract class BaseTest {

    private static final Logger logger = LoggerFactory.getLogger(BaseTest.class);

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    @BeforeMethod
    public void setUp() {
        String browser = ConfigReader.getInstance().getProperty("browser");

        logger.info("Initializing browser: {}", browser);
        driver.set(DriverFactory.createDriver(browser));
        logger.info("Browser initialized successfully");
    }

    protected WebDriver getDriver() {
        return driver.get();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {

        WebDriver currentDriver = getDriver();

        try {
            if (currentDriver != null) {

                if (result.getStatus() == ITestResult.FAILURE) {

                    try {
                        ScreenshotUtils.capture(
                                currentDriver, result.getName());
                    } catch (Exception e) {
                        logger.warn("Screenshot capture failed", e);
                    }
                }

                currentDriver.quit();
            }
        } finally {
            driver.remove();
        }
    }

}
