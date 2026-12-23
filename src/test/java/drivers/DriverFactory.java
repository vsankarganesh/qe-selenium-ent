package drivers;

import java.net.MalformedURLException;
import java.net.URI;

import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import config.ConfigReader;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public abstract class DriverFactory {

    public static WebDriver createDriver(String browser) {

        String execution = ConfigReader.getInstance()
                .getProperty("execution");

        boolean headless = Boolean.parseBoolean(
                ConfigReader.getInstance().getProperty("headless"));

        switch (browser) {

            case "chrome":
                ChromeOptions chromeOptions = new ChromeOptions();

                if (headless) {
                    chromeOptions.addArguments("--headless");
                }

                if ("remote".equalsIgnoreCase(execution)) {
                    return createRemoteDriver(chromeOptions);
                }

                String chromeBinary = System.getenv("CHROME_BIN");

                if (chromeBinary != null) {
                    chromeOptions.setBinary(chromeBinary);
                    chromeOptions.addArguments("--no-sandbox");
                }

                return new ChromeDriver(chromeOptions);

            case "firefox":

                FirefoxOptions firefoxOptions = new FirefoxOptions();

                if (headless) {
                    firefoxOptions.addArguments("-headless");
                }

                return new FirefoxDriver(firefoxOptions);

            case "edge":

                EdgeOptions edgeOptions = new EdgeOptions();

                if (headless) {
                    edgeOptions.addArguments("--headless");
                }

                return new EdgeDriver(edgeOptions);

            default:
                throw new IllegalArgumentException(
                        "Unsupported browser: " + browser);
        }
    }

    private static WebDriver createRemoteDriver(
            Capabilities capabilities) {

        String gridUrl = ConfigReader.getInstance()
                .getProperty("grid.url");

        try {
            return new RemoteWebDriver(
                    URI.create(gridUrl).toURL(),
                    capabilities);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Invalid Grid URL", e);
        }
    }
}