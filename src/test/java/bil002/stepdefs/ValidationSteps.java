package bil002.stepdefs;

import bil002.pages.ValidationPage;
import io.cucumber.java.en.*;

import static org.junit.jupiter.api.Assertions.*;

public class ValidationSteps {
    private final Browser browser;
    private ValidationPage form;

    public ValidationSteps(Browser browser) {
        this.browser = browser;
    }

    @Given("kayıt formunu açtım")
    public void open() {
        form = new ValidationPage(browser.driver());
    }

    @When("yaş alanına {int} girersem")
    public void enterAge(int age) {
        form.enterAge(String.valueOf(age));
        assertEquals(String.valueOf(age), form.ageValue());
    }

    @Then("yaş alanı geçerli olmalı")
    public void accepted() {
        assertTrue(form.ageValid(), "Tarayıcı yaşı reddetti");
    }

    @Then("yaş alanı geçersiz olmalı")
    public void rejected() {
        assertFalse(form.ageValid(), "Tarayıcı aralık dışı yaşı kabul etti");
    }

    @When("yazdığım yaşı silersem")
    public void clearAge() {
        form.enterAge("");
    }

    @Then("yaş alanı boş ve geçerli olmalı")
    public void optional() {
        assertEquals("", form.ageValue());
        assertTrue(form.ageValid());
    }

    @When("e-posta alanına {string} yazarsam")
    public void enterEmail(String value) {
        form.enterEmail(value);
    }

    @Then("e-posta alanı geçersiz olmalı")
    public void invalidEmail() {
        assertFalse(form.emailValid());
    }

    @Then("e-posta alanı geçerli olmalı")
    public void validEmail() {
        assertTrue(form.emailValid());
    }
}
