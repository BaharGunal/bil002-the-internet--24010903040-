package bil002.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ValidationPage extends BasePage {
    private final By age = By.id("age");
    private final By email = By.id("email");

    public ValidationPage(WebDriver driver) {
        super(driver, "form_validation");
        visible(By.id("signup"));
    }

    public void enterAge(String value) {
        enter(age, value);
    }

    public void enterEmail(String value) {
        enter(email, value);
    }

    private void enter(By field, String value) {
        WebElement input = visible(field);
        input.clear();
        input.sendKeys(value);
    }

    public String ageValue() {
        return visible(age).getDomProperty("value");
    }

    public boolean ageValid() {
        return visible(age).getDomProperty("validationMessage").isEmpty();
    }

    public boolean emailValid() {
        return visible(email).getDomProperty("validationMessage").isEmpty();
    }
}
