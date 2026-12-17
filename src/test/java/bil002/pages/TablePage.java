package bil002.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.math.BigDecimal;
import java.util.List;

import static org.openqa.selenium.support.ui.ExpectedConditions.*;

public class TablePage extends BasePage {
    private final By rows = By.cssSelector("#table2 tbody tr");
    private final By surnameHeader = By.cssSelector("#table2 thead th:first-child");
    private final By amountHeader = By.cssSelector("#table2 thead th:nth-child(4)");

    public TablePage(WebDriver driver) {
        super(driver, "tables");
        visible(rows);
    }

    public void sortBySurname() {
        sort(surnameHeader, "Asc");
    }

    public void sortByAmount(boolean descending) {
        sort(amountHeader, "Asc");
        if (descending) sort(amountHeader, "Desc");
    }

    private void sort(By header, String direction) {
        click(header);
        wait.until(attributeContains(header, "class", "tablesorter-header" + direction));
    }

    public List<String> surnames() {
        return visibleCells("last-name");
    }

    public List<BigDecimal> amounts() {
        return visibleCells("dues").stream()
                .map(text -> new BigDecimal(text.replace("$", ""))).toList();
    }

    private List<String> visibleCells(String column) {
        By cells = By.cssSelector("#table2 tbody td." + column);
        return wait.until(visibilityOfAllElementsLocatedBy(cells)).stream()
                .map(WebElement::getText).toList();
    }

    public List<String> records() {
        return driver.findElements(rows).stream().map(WebElement::getText).toList();
    }
}
