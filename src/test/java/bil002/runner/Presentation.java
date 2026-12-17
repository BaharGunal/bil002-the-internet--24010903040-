package bil002.runner;

import io.cucumber.plugin.ConcurrentEventListener;
import io.cucumber.plugin.event.EventPublisher;
import io.cucumber.plugin.event.PickleStepTestStep;
import io.cucumber.plugin.event.Status;
import io.cucumber.plugin.event.TestStepFinished;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Objects;

// Only the sequential Maven presentation profile loads this listener.
public final class Presentation implements ConcurrentEventListener {
    private static ChromeDriver window;
    private static boolean paused;
    private final String panel;

    public Presentation() {
        try (var input = Objects.requireNonNull(getClass().getResourceAsStream("/sunum.js"))) {
            panel = new String(input.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public static ChromeDriver open() {
        if (window == null) {
            window = new ChromeDriver(new ChromeOptions().addArguments("--start-maximized"));
            window.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(35))
                    .scriptTimeout(Duration.ofMinutes(5));
        } else {
            window.manage().deleteAllCookies();
            window.executeScript("localStorage.clear(); sessionStorage.clear();");
        }
        return window;
    }

    public static void close() {
        if (window != null) {
            window.quit();
            window = null;
            paused = false;
        }
    }

    @Override
    public void setEventPublisher(EventPublisher publisher) {
        publisher.registerHandlerFor(TestStepFinished.class, this::showResult);
    }

    private void showResult(TestStepFinished event) {
        if (window == null || !(event.getTestStep() instanceof PickleStepTestStep step)
                || event.getResult().getStatus() != Status.PASSED) return;

        var scenario = event.getTestCase();
        var steps = scenario.getTestSteps().stream().filter(PickleStepTestStep.class::isInstance).toList();
        int number = steps.indexOf(step) + 1;
        String label = step.getStep().getKeyword().trim() + " " + step.getStep().getText();
        paused = Boolean.TRUE.equals(window.executeAsyncScript(panel, scenario.getName(),
                label, number, steps.size(), paused));
    }
}
