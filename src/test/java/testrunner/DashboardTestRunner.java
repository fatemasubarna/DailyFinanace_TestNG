package testrunner;

import config.Setup;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.UserLoginPage;
import utils.Utils;

import java.time.Duration;

public class DashboardTestRunner extends Setup {
    @Test
    public void updateUserEmailTest() throws InterruptedException {
        // Initialize page objects
        UserLoginPage userLogin = new UserLoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        // Step 1: Login with registered user
        userLogin.doUserLogin(Utils.registeredEmail, Utils.registerPassword);

        // Step 2: Click on user profile icon
        dashboardPage.clickUserProfileIcon();
        // click the menu profile
        dashboardPage.menuProfile.click();

        //click edit button go for update page
        dashboardPage.btnEditProfile.click();

        // Step 3: Wait for profile panel to appear
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(dashboardPage.getEmailField()));

        // Step 4: Generate a new random Gmail
        String newEmail = "testuser" + Utils.randomId(1000, 9999) + "@gmail.com";

        // Step 5: Update email field
        WebElement email = dashboardPage.getEmailField();
        email.click();
        email.sendKeys(Keys.chord(Keys.COMMAND, "a"));
        email.sendKeys(Keys.BACK_SPACE);
// Now type
        email.sendKeys(newEmail);
        email.sendKeys(Keys.TAB);

       // Step 6: Click save/update button
        dashboardPage.getUpdateProfileButton().click();
//
//
//        // Update Utils.registeredEmail for future tests
        Utils.updatedEmail = newEmail;
//
//        // logout from account
//        dashboardPage.btnLogout.click();

    }
}