package bil002.stepdefs;

import bil002.pages.TablePage;
import io.cucumber.java.en.*;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TableSteps {
    private final Browser browser;
    private TablePage table;
    private List<String> originalRows;
    private List<BigDecimal> amounts;

    public TableSteps(Browser browser) {
        this.browser = browser;
    }

    @Given("borç tablosunu açtım")
    public void open() {
        table = new TablePage(browser.driver());
        originalRows = table.records();
        amounts = table.amounts();
        assertTrue(amounts.stream().distinct().count() > 1, "Farklı tutarlar bulunmalı");
        assertEquals(originalRows.size(), amounts.size());
    }

    @When("borçları küçükten büyüğe sıralarsam")
    public void ascending() {
        table.sortByAmount(false);
    }

    @When("borçları büyükten küçüğe sıralarsam")
    public void descending() {
        table.sortByAmount(true);
    }

    @Then("tutarlar sayısal olarak artan sırada olmalı")
    public void increasing() {
        assertEquals(amounts.stream().sorted().toList(), table.amounts());
    }

    @Then("tutarlar sayısal olarak azalan sırada olmalı")
    public void decreasing() {
        assertEquals(amounts.stream().sorted(Comparator.reverseOrder()).toList(), table.amounts());
    }

    @When("kayıtları soyadına göre sıralarsam")
    public void bySurname() {
        table.sortBySurname();
    }

    @Then("soyadları alfabetik sırada olmalı")
    public void alphabetical() {
        List<String> names = table.surnames();
        assertEquals(originalRows.size(), names.size());
        assertEquals(names.stream().sorted().toList(), names);
    }

    @Then("her kişinin borcu ve iletişim bilgileri korunmalı")
    public void unchanged() {
        assertEquals(originalRows.stream().sorted().toList(), table.records().stream().sorted().toList());
    }
}
