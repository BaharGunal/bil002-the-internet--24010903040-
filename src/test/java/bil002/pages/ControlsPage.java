package bil002.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static org.openqa.selenium.support.ui.ExpectedConditions.*;

public class ControlsPage extends BasePage {
    private final By text = By.cssSelector("#input-example input");
    private final By toggleText = By.cssSelector("#input-example button");
    private final By checkbox = By.cssSelector("#checkbox-example input[type='checkbox']");
    private final By toggleCheckbox = By.cssSelector("#checkbox-example button");

    public ControlsPage(WebDriver driver) {
        super(driver, "dynamic_controls");
        visible(checkbox);
        visible(text);
    }

    public boolean editable() {
        return visible(text).isEnabled();
    }

    public void enable() {
        click(toggleText);
        wait.until(elementToBeClickable(text));
    }

    public void disable() {
        click(toggleText);
        wait.until(d -> !d.findElement(text).isEnabled());
    }

    public void write(String note) {
        visible(text).sendKeys(note);
    }

    public String value() {
        return visible(text).getDomProperty("value");
    }

    public void select() {
        click(checkbox);
    }

    public boolean selected() {
        return visible(checkbox).isSelected();
    }

    public void remove() {
        click(toggleCheckbox);
        wait.until(numberOfElementsToBe(checkbox, 0));
    }

    public boolean absent() {
        return driver.findElements(checkbox).isEmpty();
    }

    public void restore() {
        click(toggleCheckbox);
        wait.until(elementToBeClickable(checkbox));
    }
}
