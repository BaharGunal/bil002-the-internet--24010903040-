package bil002.stepdefs;

import bil002.pages.ControlsPage;
import io.cucumber.java.en.*;

import static org.junit.jupiter.api.Assertions.*;

public class ControlSteps {
    private final Browser browser;
    private ControlsPage page;

    public ControlSteps(Browser browser) {
        this.browser = browser;
    }

    @Given("dinamik kontrolleri açtım")
    public void open() {
        page = new ControlsPage(browser.driver());
    }

    @Then("metin alanı düzenlemeye kapalı olmalı")
    public void locked() {
        assertFalse(page.editable());
    }

    @When("metin alanını etkinleştirip {string} yazarsam")
    public void write(String note) {
        page.enable();
        page.write(note);
    }

    @When("metin alanını tekrar kapatırsam")
    public void disable() {
        page.disable();
    }

    @Then("metin alanında {string} okunmalı")
    public void checkNote(String note) {
        assertEquals(note, page.value());
    }

    @When("onay kutusunu işaretlersem")
    public void select() {
        page.select();
        assertTrue(page.selected());
    }

    @When("onay kutusunu kaldırırsam")
    public void remove() {
        page.remove();
    }

    @Then("onay kutusu sayfada bulunmamalı")
    public void absent() {
        assertTrue(page.absent());
    }

    @When("onay kutusunu geri getirirsem")
    public void restore() {
        page.restore();
    }

    @Then("yeni onay kutusu işaretsiz olmalı")
    public void unchecked() {
        assertFalse(page.selected());
    }
}
