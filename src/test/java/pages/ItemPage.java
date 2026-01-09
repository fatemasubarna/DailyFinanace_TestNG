package pages;

import config.Setup;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ItemPage extends Setup {

    // ===== Add Cost Button =====
    @FindBy(className = "add-cost-button")
    public WebElement btnAddCost;

    // ===== Add Cost Form =====
    @FindBy(id = "itemName")
    WebElement txtItemName;

    @FindBy(id = "amount")
    WebElement txtAmount;

    @FindBy(id = "remarks")
    WebElement txtRemarks;

    @FindBy(className = "submit-button")
    WebElement btnCostSubmit;

    // ===== Item List =====
    private By itemRows = By.xpath("//table/tbody/tr");

    WebDriverWait wait;

    public ItemPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Click Add Cost button and wait for form
    public void clickAddCost() {
        wait.until(ExpectedConditions.elementToBeClickable(btnAddCost)).click();
        wait.until(ExpectedConditions.visibilityOf(txtItemName));
    }

    // Add item with ALL fields
    public void addItemAllFields(String itemName, String amount, String remarks) {
        wait.until(ExpectedConditions.visibilityOf(txtItemName)).clear();
        txtItemName.sendKeys(itemName);

        txtAmount.clear();
        txtAmount.sendKeys(amount);

        txtRemarks.sendKeys(remarks);

        btnCostSubmit.click();

        // Handle success alert
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();

        // Wait until the new item appears in the table
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(itemRows, 0));
    }

    // Add item with ONLY mandatory fields
    public void addItemMandatoryFields(String itemName, String amount) {
        wait.until(ExpectedConditions.visibilityOf(txtItemName)).clear();
        txtItemName.sendKeys(itemName);

        txtAmount.clear();
        txtAmount.sendKeys(amount);

        btnCostSubmit.click();

        // Handle success alert
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();

        // Wait until the new item appears in the table
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(itemRows, 0));
    }

    // Get total number of items in the table
    public int getItemCount() {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(itemRows));
        return driver.findElements(itemRows).size();
    }

    // Check if a specific item exists in the table
    public boolean isItemPresent(String itemName) {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(itemRows));
        for (WebElement row : driver.findElements(itemRows)) {
            if (row.getText().contains(itemName)) {
                return true;
            }
        }
        return false;
    }
}
