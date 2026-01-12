package testrunner;

import config.Setup;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.UserLoginPage;
import utils.Utils;

import java.time.Duration;

public class LoginWithUpdatedEmailTestRunner extends Setup {
    @Test(priority = 1, description = "User Login with Previous Email")
    public void UserLoginwithPreviousEmail() {
        UserLoginPage userloginPage = new UserLoginPage(driver);
        userloginPage.doUserLogin(Utils.registeredEmail, Utils.registerPassword);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(userloginPage.invalidCredentialMessage));

        Assert.assertEquals(
                userloginPage.invalidCredentialMessage.getText(),
                "Invalid email or password",
                "❌ Incorrect error message shown"
        );
    }

    @Test(priority = 2, description = "Login using updated email and registered password")
    public void loginWithUpdatedEmailTest() {
        // Initialize login page
        UserLoginPage userLoginPage = new UserLoginPage(driver);

        // Perform login with updated email
        userLoginPage.doUserLogin(Utils.updatedEmail, Utils.registerPassword);

        // Wait for either dashboard or invalid login message
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Example: wait for some element that confirms login success
        // Replace 'dashboardWelcomeMessage' with an actual element from your dashboard
//        try {
//            wait.until(ExpectedConditions.visibilityOf(userLoginPage.dashboardWelcomeMessage));
//
//            // If visible, login successful
//            Assert.assertTrue(userLoginPage.dashboardWelcomeMessage.isDisplayed(),
//                    "✅ Login successful with updated email.");
//
//        } catch (Exception e) {
//            // If login failed, check error message
//            wait.until(ExpectedConditions.visibilityOf(userLoginPage.invalidCredentialMessage));
//            Assert.fail("❌ Login failed with updated email: " +
//                    userLoginPage.invalidCredentialMessage.getText());
       }




}
