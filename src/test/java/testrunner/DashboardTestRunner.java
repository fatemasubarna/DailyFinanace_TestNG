package testrunner;

import config.Setup;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.UserLoginPage;
import utils.Utils;

public class DashboardTestRunner extends Setup {

    @Test
    public void profileUpdateTest() {
        // Initialize page objects
        UserLoginPage userLogin = new UserLoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);

        // Step 1: Login with registered user
        userLogin.doUserLogin(Utils.registeredEmail, Utils.registerPassword);

        // Step 2: Click on the first user profile icon
        dashboardPage.clickUserProfileIcon();

        // Step 3: Verify that profile panel is visible
        Assert.assertTrue(dashboardPage.isProfilePanelVisible(), "❌ Profile panel did not open!");
    }
}
