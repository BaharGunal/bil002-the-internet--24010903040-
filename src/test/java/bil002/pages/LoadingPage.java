package bil002.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoadingPage extends BasePage {
    private final By start = By.cssSelector("#start button");
    private final By result = By.cssSelector("#finish h4");

    public LoadingPage(WebDriver driver, int example) {
        super(driver, "dynamic_loading/" + example);
        visible(start);
    }

    public boolean resultExists() {
        return !driver.findElements(result).isEmpty();
    }

    public boolean resultHidden() {
        return !driver.findElement(result).isDisplayed();
    }

    public void startLoading() {
        click(start);
    }

    public String message() {
        return visible(result).getText();
    }
}
