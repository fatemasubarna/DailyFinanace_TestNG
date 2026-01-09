package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class DashboardPage {

    WebDriver driver;
    WebDriverWait wait;

    // User profile icon buttons
    @FindBy(css = "[type=button]")
    List<WebElement> btnUserProfileIcon;

    // Example: profile panel heading after clicking profile
    @FindBy(css = ".profile-heading")  // replace with actual selector
            WebElement profilePanelHeading;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Click first profile icon
    public void clickUserProfileIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(btnUserProfileIcon.get(0)));
        btnUserProfileIcon.get(0).click();
    }

    // Check if profile panel is visible
    public boolean isProfilePanelVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOf(profilePanelHeading));
            return profilePanelHeading.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
