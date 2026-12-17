package bil002.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.math.BigDecimal;
import java.util.List;

import static org.openqa.selenium.support.ui.ExpectedConditions.*;

public class TablePage extends BasePage {
    private final By rows = By.cssSelector("#table2 tbody tr");
    private final By surnameHeader = By.cssSelector("#table2 thead .last-name");
    private final By amountHeader = By.cssSelector("#table2 thead .dues");

    public TablePage(WebDriver driver) {
        super(driver, "tables");
        visible(rows);
    }

    public void sortBySurname() {
        sort(surnameHeader);
    }

    public void sortByAmount(boolean descending) {
        sort(amountHeader);
        if (descending) sort(amountHeader);
    }

    private void sort(By header) {
        // Tablo başlangıçta ne soyada ne de tutara göre sıralıdır, bu yüzden her tıklama sırayı değiştirir.
        List<String> before = records();
        click(header);
        wait.until(d -> {
            List<String> after = records();
            return after.size() == before.size() && !after.equals(before);
        });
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
