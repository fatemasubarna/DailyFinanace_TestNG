package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.Utils;

import java.util.List;

public class DashboardPage {
    // Profile icon button(s) on dashboard
    @FindBy(css = "[type=button]") // adjust locator if needed
    public List<WebElement> btnUserProfileIcon;

    @FindBy(xpath = "//li[text()='Profile']")
    public WebElement menuProfile;

    @FindBy(xpath = "//button[text()='Edit']")
    public WebElement btnEditProfile;


    // Email input field in profile
    @FindBy(name = "email")
    public WebElement txtUpdateemail;

    // Save/Update button in profile
    @FindBy(css = "[type=button]")
    private WebElement btnUpdate;

    //logout button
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
    public WebElement getSaveProfileButton() {
        return btnUpdate;
    }

    // Get success message element
    public WebElement getUpdateSuccessMessage() {
        return updateSuccessMessage;
    }

    // Check if profile panel is visible
    public boolean isProfilePanelVisible() {
        return txtUpdateemail.isDisplayed();
    }

}