package utils;

import org.openqa.selenium.WebDriver;

import io.qameta.allure.Allure;

import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;

import java.nio.file.Files;
import java.nio.file.Path;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.UUID;

public class ScreenshotUtils {

    public static Path capture(WebDriver driver, String testName)
            throws IOException {

        Path directory = Path.of("target/screenshots");

        Files.createDirectories(directory);

        Path screenshot = directory.resolve(
                testName + "_" + UUID.randomUUID() + ".png");

        byte[] image = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.BYTES);

        Allure.addAttachment(
                "Failure Screenshot",
                "image/png",
                new ByteArrayInputStream(image),
                ".png");

        return Files.write(screenshot, image);
    }
}