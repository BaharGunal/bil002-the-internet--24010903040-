package bil002.stepdefs;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import bil002.runner.Presentation;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

// PicoContainer her senaryo için bir Browser oluşturur; bu nesneyi yalnızca o senaryonun adımları paylaşır.
public class Browser {
    private static final boolean PRESENTING = Boolean.getBoolean("sunum");
    private ChromeDriver driver;

    @Before
    public void start() {
        if (PRESENTING) {
            driver = Presentation.open();
            return;
        }
        ChromeOptions options = new ChromeOptions();
        if (Boolean.parseBoolean(System.getProperty("headless", "true"))) {
            options.addArguments("--headless");
        }
        options.addArguments("--window-size=1440,1000");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(35));
    }

    public ChromeDriver driver() {
        return driver;
    }

    @After
    public void stop(Scenario scenario) {
        if (driver == null) return;
        try {
            if (scenario.isFailed()) {
                byte[] png = driver.getScreenshotAs(OutputType.BYTES);
                scenario.attach(png, "image/png", scenario.getName());
                Path dir = Files.createDirectories(Path.of(PRESENTING ? "target/sunum" : "target", "screenshots"));
                Files.write(dir.resolve(scenario.getUri().getSchemeSpecificPart().replaceAll(".*/", "")
                        + "-" + scenario.getLine() + ".png"), png);
            }
        } catch (IOException | org.openqa.selenium.WebDriverException error) {
            scenario.log("Ekran görüntüsü kaydedilemedi. " + error.getMessage());
        } finally {
            if (!PRESENTING) driver.quit();
        }
    }

    @AfterAll
    public static void finishPresentation() {
        if (PRESENTING) Presentation.close();
    }
}
