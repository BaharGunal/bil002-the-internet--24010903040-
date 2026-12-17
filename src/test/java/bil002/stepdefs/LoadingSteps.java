package bil002.stepdefs;

import bil002.pages.LoadingPage;
import io.cucumber.java.en.*;

import static org.junit.jupiter.api.Assertions.*;

public class LoadingSteps {
    private final Browser browser;
    private LoadingPage page;

    public LoadingSteps(Browser browser) {
        this.browser = browser;
    }

    @Given("sonucun başlangıçta gizlendiği örneği açtım")
    public void hidden() {
        page = new LoadingPage(browser.driver(), 1);
        assertTrue(page.resultExists());
        assertTrue(page.resultHidden());
    }

    @Given("sonucun sonradan eklendiği örneği açtım")
    public void absent() {
        page = new LoadingPage(browser.driver(), 2);
        assertFalse(page.resultExists());
    }

    @When("yüklemeyi başlatırsam")
    public void load() {
        page.startLoading();
    }

    @Then("ekranda {string} mesajını görmeliyim")
    public void check(String expected) {
        assertEquals(expected, page.message());
    }
}
