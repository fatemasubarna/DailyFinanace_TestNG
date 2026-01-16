package pages;

import config.Setup;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class DashboardPage extends Setup {
    @FindBy(css = "h2")
    WebElement userDailyCostsLabel;
    @FindBy(css = "h2")
    WebElement adminDashboardLabel;
    // Profile icon button(s) on dashboard
    @FindBy(css = "[type=button]")
    public List<WebElement> btnUserProfileIcon;

    @FindBy(xpath = "//li[text()='Profile']")
    public WebElement menuProfile;

    @FindBy(xpath = "//button[text()='Edit']")
    public WebElement btnEditProfile;

    // Email input field in profile
    @FindBy(xpath = "//input[@name='email' and @type='email']")
    public WebElement txtUpdateemail;

    // Update button in profile
    @FindBy(xpath = "//button[normalize-space()='Update']")
    public WebElement btnUpdate;

    // Logout button
    @FindBy(xpath = "//li[@role='menuitem' and normalize-space(text())='Logout']")
    public WebElement btnLogout;

    // Success message after profile update
    @FindBy(css = ".success-message")
    private WebElement updateSuccessMessage;

    private WebDriver driver;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Click on the first user profile icon
    public void clickUserProfileIcon() {
        btnUserProfileIcon.get(0).click();
    }

    // Get email field element
    public WebElement getEmailField() {
        return txtUpdateemail;
    }

    // Get save/update button element
    public WebElement getUpdateProfileButton() {
        return btnUpdate;
    }

    public void userTableTitleAssertion() {
        assertionEqual(userDailyCostsLabel, "User Daily Costs");
    }

    public void adminTableTitleAssertion() {
        assertionEqual(adminDashboardLabel, "Admin Dashboard");
    }

    // Get save/update button element
    public void logout() {
        clickUserProfileIcon();
        btnLogout.click();
    }


    }